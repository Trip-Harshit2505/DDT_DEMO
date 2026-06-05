package utilities;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.*;

public class ExcelUtils {

    public static Object[][] getExcelData()
            throws Exception {

        FileInputStream fis =
                new FileInputStream(
                        "src/test/resources/testdata.xlsx");

        XSSFWorkbook wb =
                new XSSFWorkbook(fis);

        XSSFSheet sheet =
                wb.getSheet("Sheet1");

        int rows =
                sheet.getLastRowNum();

        Object[][] data =
                new Object[rows][2];

        for(int i = 1; i <= rows; i++) {

            data[i - 1][0] =
                    sheet.getRow(i)
                            .getCell(0)
                            .toString();

            data[i - 1][1] =
                    sheet.getRow(i)
                            .getCell(1)
                            .toString();
        }

        wb.close();

        return data;
    }
}
