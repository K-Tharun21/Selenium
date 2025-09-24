package html;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class usingAbsolutePath {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/THARUN/Desktop/SampleWebPage.html");
		WebElement un = driver.findElement(By.id("User"));
		un.sendKeys("Facebook");
		WebElement pwd = driver.findElement(By.id("Password"));
		pwd.sendKeys("1234567890");
		WebElement FP = driver.findElement(By.xpath("./html/body/a"));
	FP.click();
		driver.quit();
	}
}
