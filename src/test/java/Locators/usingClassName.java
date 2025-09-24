package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class usingClassName {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		driver.findElement(By.className("inputtext")).sendKeys("Ram");
		driver.findElement(By.className("_9npi")).sendKeys("123");
		driver.findElement(By.className("_6lth")).click();
		Thread.sleep(3000);
		driver.quit();
	}
}