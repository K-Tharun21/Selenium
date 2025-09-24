package Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFrames {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.zomato.com/Restaurents/reviews");
		Thread.sleep(1000);
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(1000);
		driver.switchTo().frame("auth-login-ui");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@type=\"number\"]")).sendKeys("987456321");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//i[@class=\"sc-rbbb40-1 cLEXmC sc-re4bd0-1 bKymEa\"]")).click();
		Thread.sleep(1000);
		driver.switchTo().defaultContent();
		Thread.sleep(1000);
		WebElement s = driver.findElement(By.linkText("Reviews"));
		System.out.println(s.getText());
		driver.quit();
	}
}
