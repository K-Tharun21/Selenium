package Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFrameUsingIndexAndWebElementTask {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
//		driver.findElement(By.xpath("//iframe[@class=\"w-full h-96\"]"));
//		Thread.sleep(1000);
		driver.switchTo().frame("w-full h-96");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id=\"username\"]")).sendKeys("skdjfh");
		Thread.sleep(1000);
		driver.findElement(By.id("password")).sendKeys("jhdbsf");
		Thread.sleep(1000);
		driver.findElement(By.id("submitButton")).click();
		driver.quit();
	}
}
