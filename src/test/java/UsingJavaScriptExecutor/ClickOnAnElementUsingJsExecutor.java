package UsingJavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickOnAnElementUsingJsExecutor {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.facebook.com/");
		WebElement sf = driver.findElement(By.id("email"));
		WebElement btn = driver.findElement(By.xpath("//button[@name=\"login\"]"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].value=arguments[1]", sf,"Mobiles");
		Thread.sleep(3000);
		js.executeScript("arguments[0].click()", btn);
		Thread.sleep(5000);
		driver.quit();
	}
}
