package utilities;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public final class ExcelUtils {
    private static final DataFormatter FORMATTER = new DataFormatter();
    private ExcelUtils() { }

    public static String getCellData(Path file, String sheetName, int rowIndex, int columnIndex) {
        try (InputStream input = Files.newInputStream(file); Workbook workbook = WorkbookFactory.create(input)) {
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) throw new IllegalArgumentException("Sheet not found: " + sheetName);
            Row row = sheet.getRow(rowIndex);
            if (row == null) return "";
            Cell cell = row.getCell(columnIndex, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
            return cell == null ? "" : FORMATTER.formatCellValue(cell).trim();
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read workbook " + file, e);
        }
    }

    public static int getRowCount(Path file, String sheetName) {
        return withWorkbook(file, workbook -> {
            Sheet sheet = requireSheet(workbook, sheetName);
            return sheet.getPhysicalNumberOfRows();
        });
    }

    public static int getColumnCount(Path file, String sheetName) {
        return withWorkbook(file, workbook -> {
            Sheet sheet = requireSheet(workbook, sheetName);
            int maximum = 0;
            for (Row row : sheet) if (row.getLastCellNum() > maximum) maximum = row.getLastCellNum();
            return maximum;
        });
    }

    /** Returns row values, including the header row; blank/missing cells become empty strings. */
    public static List<String[]> readRows(Path file, String sheetName) {
        return withWorkbook(file, workbook -> {
            Sheet sheet = requireSheet(workbook, sheetName);
            int columns = 0;
            for (Row row : sheet) if (row.getLastCellNum() > columns) columns = row.getLastCellNum();
            List<String[]> values = new ArrayList<>();
            for (int rowIndex = 0; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
                Row row = sheet.getRow(rowIndex);
                String[] rowValues = new String[columns];
                for (int column = 0; column < columns; column++) {
                    Cell cell = row == null ? null : row.getCell(column, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
                    rowValues[column] = cell == null ? "" : FORMATTER.formatCellValue(cell).trim();
                }
                values.add(rowValues);
            }
            return values;
        });
    }

    public static void writeCell(Path file, String sheetName, int rowIndex, int columnIndex, String value) {
        update(file, sheetName, rowIndex, columnIndex, value);
    }

    public static void updateCell(Path file, String sheetName, int rowIndex, int columnIndex, String value) {
        update(file, sheetName, rowIndex, columnIndex, value);
    }

    public static void ensureSheets(Path file, List<String> sheetNames) {
        withWritableWorkbook(file, workbook -> {
            for (String name : sheetNames) if (workbook.getSheet(name) == null) workbook.createSheet(name);
            for (int index = workbook.getNumberOfSheets() - 1; index >= 0; index--) {
                Sheet sheet = workbook.getSheetAt(index);
                if (!sheetNames.contains(sheet.getSheetName()) && isCompletelyBlank(sheet)) {
                    workbook.removeSheetAt(index);
                }
            }
            return null;
        });
    }

    public static void writeRows(Path file, String sheetName, int startRowIndex, List<String[]> rows) {
        if (startRowIndex < 0) throw new IllegalArgumentException("Row index must not be negative");
        withWritableWorkbook(file, workbook -> {
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) sheet = workbook.createSheet(sheetName);
            for (int rowOffset = 0; rowOffset < rows.size(); rowOffset++) {
                Row row = sheet.getRow(startRowIndex + rowOffset);
                if (row == null) row = sheet.createRow(startRowIndex + rowOffset);
                String[] values = rows.get(rowOffset);
                for (int column = 0; column < values.length; column++) {
                    Cell cell = row.getCell(column);
                    if (cell == null) cell = row.createCell(column);
                    if (values[column] == null) cell.setBlank(); else cell.setCellValue(values[column]);
                }
            }
            return null;
        });
    }

    private static void update(Path file, String sheetName, int rowIndex, int columnIndex, String value) {
        if (rowIndex < 0 || columnIndex < 0) throw new IllegalArgumentException("Cell indexes must not be negative");
        withWritableWorkbook(file, workbook -> {
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) sheet = workbook.createSheet(sheetName);
            Row row = sheet.getRow(rowIndex);
            if (row == null) row = sheet.createRow(rowIndex);
            Cell cell = row.getCell(columnIndex);
            if (cell == null) cell = row.createCell(columnIndex);
            if (value == null) cell.setBlank(); else cell.setCellValue(value);
            return null;
        });
    }

    private static Sheet requireSheet(Workbook workbook, String name) {
        Sheet sheet = workbook.getSheet(name);
        if (sheet == null) throw new IllegalArgumentException("Sheet not found: " + name);
        return sheet;
    }

    private static boolean isCompletelyBlank(Sheet sheet) {
        for (Row row : sheet) {
            for (Cell cell : row) {
                if (cell != null && !FORMATTER.formatCellValue(cell).isBlank()) return false;
            }
        }
        return true;
    }

    private interface WorkbookFunction<T> { T apply(Workbook workbook); }

    private static <T> T withWorkbook(Path file, WorkbookFunction<T> action) {
        try (InputStream input = Files.newInputStream(file); Workbook workbook = WorkbookFactory.create(input)) {
            return action.apply(workbook);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to process workbook " + file, e);
        }
    }

    private static <T> T withWritableWorkbook(Path file, WorkbookFunction<T> action) {
        try {
            if (file.getParent() != null) Files.createDirectories(file.getParent());
            Workbook workbook;
            if (Files.exists(file) && Files.size(file) > 0) {
                try (InputStream input = Files.newInputStream(file)) { workbook = WorkbookFactory.create(input); }
            } else {
                workbook = new XSSFWorkbook();
            }
            try (workbook) {
                T result = action.apply(workbook);
                try (OutputStream output = Files.newOutputStream(file)) { workbook.write(output); }
                return result;
            }
        } catch (IOException e) {
            throw new IllegalStateException("Unable to update workbook " + file, e);
        }
    }
}