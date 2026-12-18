package tests;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilities.ExcelUtils;
import utilities.TestDataUtils;

public class ExcelUtilsTest {
    @Test(groups = "smoke")
    public void readsWritesAndUpdatesWorkbookCells() throws Exception {
        Path workbook = Files.createTempFile("hrms-excel-test-", ".xlsx");
        try {
            ExcelUtils.writeRows(workbook, "Data", 0, List.of(
                    new String[] {"name", "status"},
                    new String[] {"sample", "new"}));
            Assert.assertEquals(ExcelUtils.getRowCount(workbook, "Data"), 2);
            Assert.assertEquals(ExcelUtils.getColumnCount(workbook, "Data"), 2);
            Assert.assertEquals(ExcelUtils.getCellData(workbook, "Data", 1, 0), "sample");

            ExcelUtils.updateCell(workbook, "Data", 1, 1, "updated");
            Assert.assertEquals(ExcelUtils.getCellData(workbook, "Data", 1, 1), "updated");
            Assert.assertEquals(ExcelUtils.readRows(workbook, "Data").get(1)[1], "updated");
        } finally {
            Files.deleteIfExists(workbook);
        }
    }

    @Test(groups = "smoke")
    public void loginDataProviderReadsExcelRows() {
        TestDataUtils.ensureWorkbookSheets();
        Object[][] data = TestDataUtils.loginData();
        Assert.assertTrue(data.length > 0, "Excel login DataProvider has no data rows");
        Assert.assertEquals(data[0].length, 2);
    }
}
