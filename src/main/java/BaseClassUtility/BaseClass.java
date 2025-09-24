package BaseClassUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {

	@BeforeSuite
	public void BS() {
		System.out.println("Connect to Data Base");
	}
	
	@AfterSuite
	public void AS() {
		System.out.println("Disconect from the Data Base");
	}
	
	@BeforeTest
	public void BT() {
		System.out.println("Before Test configuration Parallel Execution");
	}
	
	@AfterTest
	public void AT() {
		System.out.println("After Test Close Parallel Execution");
	}
	
	@AfterClass
	public void AC() {
		System.out.println("Quite the Browser");
	}
	
	@BeforeClass
	public void BC() {
		System.out.println("Launch the Browser");
	}
	
	@BeforeMethod
	public void BM() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.facebook.com/");
		driver.quit();
		System.out.println("Login");
	}
	
	@AfterMethod
	public void AM() {
		System.out.println("Logout");
	}
}