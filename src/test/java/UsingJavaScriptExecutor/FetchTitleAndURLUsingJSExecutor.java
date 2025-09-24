package UsingJavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchTitleAndURLUsingJSExecutor {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("https://www.flipkart.com");
	JavascriptExecutor js = (JavascriptExecutor)driver;
	System.out.println(js.executeScript("return document.title"));
	System.out.println(js.executeScript("return document.URL"));
	//Refresh the Web Page
	js.executeScript("history.go(0)");
	Thread.sleep(3000);
	driver.quit();
	}
}