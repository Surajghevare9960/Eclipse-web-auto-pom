package utilities;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.testng.annotations.DataProvider;

public final class TestDataUtils {
    private static final List<String> SHEETS = List.of(
            "Login", "Employee", "Attendance", "Leave", "Holiday", "Payroll", "Recruitment", "Performance");

    private TestDataUtils() { }

    public static Path workbookPath() {
        return Path.of(ConfigReader.get("testdata.path", "src/test/resources/TestData.xlsx"));
    }

    public static void ensureWorkbookSheets() {
        ExcelUtils.ensureSheets(workbookPath(), SHEETS);
        if (ExcelUtils.getRowCount(workbookPath(), "Login") == 0) {
            ExcelUtils.writeRows(workbookPath(), "Login", 0, List.of(
                    new String[] {"username", "password"},
                    new String[] {ConfigReader.get("login.username", "admin@demo.com"), ConfigReader.get("login.password", "admin")}));
        }
        if (ExcelUtils.getRowCount(workbookPath(), "Employee") == 0) {
            ExcelUtils.writeRows(workbookPath(), "Employee", 0, List.of(
                    new String[] {"initial", "firstName", "branch", "grade", "joiningDate", "shift", "designation", "department"},
                    new String[] {"Mr.", "Test", "Himmatnagar", "FTC", "01/12/2026", "GEN", "Fitter", "Admin"}));
        }
    }

    public static Object[][] rows(String sheetName, int expectedColumns) {
        ensureWorkbookSheets();
        List<String[]> rows = ExcelUtils.readRows(workbookPath(), sheetName);
        if (rows.size() < 2) throw new IllegalStateException("No data rows found in Excel sheet: " + sheetName);
        List<Object[]> data = new ArrayList<>();
        for (int rowIndex = 1; rowIndex < rows.size(); rowIndex++) {
            String[] row = rows.get(rowIndex);
            boolean blank = true;
            for (String value : row) if (value != null && !value.isBlank()) { blank = false; break; }
            if (blank) continue;
            if (row.length < expectedColumns) throw new IllegalStateException("Expected " + expectedColumns + " columns in " + sheetName + " row " + (rowIndex + 1));
            Object[] values = new Object[expectedColumns];
            System.arraycopy(row, 0, values, 0, expectedColumns);
            data.add(values);
        }
        return data.toArray(Object[][]::new);
    }

    @DataProvider(name = "loginData", parallel = false)
    public static Object[][] loginData() { return rows("Login", 2); }

    @DataProvider(name = "employeeData", parallel = false)
    public static Object[][] employeeData() { return rows("Employee", 8); }
}