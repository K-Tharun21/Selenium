package UtilizingTakeScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShotOfAWebElement {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.flipkart.com");
		WebElement ss =  driver.findElement(By.xpath("//img[@title=\"Flipkart\"]"));
		Thread.sleep(3000);
		File src = ss.getScreenshotAs(OutputType.FILE);
		File dest = new File("./ScreenShot/Flipkart.png");
		//FileHandler.copy(src, dest);
		FileUtils.copyFile(src, dest);
		driver.quit();
	}
}
