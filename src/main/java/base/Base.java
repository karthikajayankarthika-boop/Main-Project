 package base;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


public class Base {
	
	public WebDriver driver;
	String baseurl="https://ecomgrove.in/";
	
	ExtentHtmlReporter report;
	protected ExtentTest test;
	protected ExtentReports extent;
	
	

	@BeforeTest
	public void setup() {
		
		report=new ExtentHtmlReporter("./MainReport/MainProjectReport.html");
		report.config().setDocumentTitle("Automation Testing");
		report.config().setReportName("Main Project Report");
		report.config().setTheme(Theme.DARK);
		
		extent=new ExtentReports();
		extent.attachReporter(report); 
		
		extent.setSystemInfo("OS", "windows");
		extent.setSystemInfo("Batch", "September");
		extent.setSystemInfo("TesterName", "Karthika");
		extent.setSystemInfo("Browser", "Chrome");
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@BeforeMethod
	public void start(Method method) {
		driver.get(baseurl);
		 test = extent.createTest(method.getName()); 
		
	}
		
	@AfterMethod
	public void report(ITestResult result) {
		
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL, "Test case field"+result.getName());
			test.log(Status.FAIL, "Test case failed"+result.getThrowable());
		}
		else if(result.getStatus()==ITestResult.SKIP)
		{
			test.log(Status.SKIP, "Test case skipped"+result.getName());
			test.log(Status.SKIP, "Test case skipped"+result.getThrowable());			
		}
		else if(result.getStatus()==ITestResult.SUCCESS)
		{
			test.log(Status.PASS, "Test case passed"+result.getName());			
		}
		
	}
	@AfterTest
	public void end() {
		extent.flush();
		driver.quit();
	}

}
