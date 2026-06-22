package listeners;

import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class mylistener implements ITestListener {
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();


    public void onStart(ITestContext context) {
        System.out.println("Test execution is starting......");
        ExtentSparkReporter sparkreporter=new ExtentSparkReporter("D:\\Eclipse-Workspace\\Selenium_TestNG\\target\\extent-reports\\report1.html");
        sparkreporter.config().setReportName("Automation Report");
        sparkreporter.config().setDocumentTitle("Testing Extent Report");
        sparkreporter.config().setTheme(Theme.DARK);
        extent=new ExtentReports();
        extent.setSystemInfo("OS",System.getProperty("os.name"));
        extent.setSystemInfo("Responsible Person","Bibhu");
        extent.attachReporter(sparkreporter);
    }

    public void onTestStart(ITestResult result) {
        System.out.println("On Test start......");
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    public void onTestSuccess(ITestResult result) {
        System.out.println("Test is passed......");
        test.get().pass("Passed::::"+result.getMethod().getMethodName());
    }

    public void onTestFailure(ITestResult result) {
        System.out.println("Test is failed......");
        test.get().fail("Failed:::"+result.getMethod().getMethodName());
    }

    public void onTestSkipped(ITestResult result) {
        System.out.println("Test is skipped......");
        test.get().skip("Skipped::::"+result.getMethod().getMethodName());
    }

    public void onFinish(ITestContext context) {
        System.out.println("Context is finished......");
        extent.flush();
    }
}
