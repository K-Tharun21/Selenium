package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class usingNameLocator {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(3000);
		driver.findElement(By.name("name")).sendKeys("Ram");
		driver.findElement(By.name("email")).sendKeys("123");
		driver.findElement(By.name("password")).sendKeys("Ram123");
		driver.quit();
	}
}