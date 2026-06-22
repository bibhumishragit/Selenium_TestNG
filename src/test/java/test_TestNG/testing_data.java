package test_TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class testing_data {
    @Test(priority=1,dataProvider = "usercredentials",dataProviderClass = testing_TestNG.class)
    public void test_method1(String email, String password){
        System.out.println(email);
        System.out.println(password);
    }

    @Test(priority=2,dataProvider = "read_Exceldata",dataProviderClass = testing_TestNG.class)
    public void read_datafrom_Excel(String data1, String data2){
        System.out.println(data1);
        System.out.println(data2);
    }

    @Test(priority = 3)
    public void test_method2(){
        Assert.fail();
    }

    @Test(priority = 4,dependsOnMethods = "test_method2")
    public void test_method3(){
        System.out.println("test_method3");
    }
}
