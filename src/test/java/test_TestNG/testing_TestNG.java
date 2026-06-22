package test_TestNG;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class testing_TestNG {
    @DataProvider(name="usercredentials")
    public Object[][] data(){
        return new Object[][]{
                {"bibhu@gmail.com","test@123"},
                {"prasad@gmail.com","test@1234"},
                {"Mishra@gmail.com","test@1235"}
        };
    }

    @DataProvider(name="read_Exceldata")
    public Object[][] read_Exceldata() throws IOException {
        String filepath="src/test/resources/TestData.xlsx";
        String sheetname="Sheet1";
        return read_data(filepath,sheetname);
    }
    public static Object[][] read_data(String filepath, String sheetname) throws IOException {
        FileInputStream fis=new FileInputStream(filepath);
        Workbook wb=new XSSFWorkbook(fis);
        Sheet sheet=wb.getSheet(sheetname);
        int rowcount=sheet.getLastRowNum();
        int colcount=sheet.getRow(0).getPhysicalNumberOfCells();
        Object[][] data=new Object[rowcount-1][colcount];
        for(int i=1;i<rowcount;i++){
            Row row=sheet.getRow(i);
            for(int j=0;j<colcount;j++){
                Cell cell=row.getCell(j);
                data[i-1][j]=(cell==null) ?"": cell.toString();
            }
        }
        wb.close();
        fis.close();
        return data;
    }
}
