package UtilizingTakeScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShotOfAWebPage {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.swiggy.com/restaurants");
		TakesScreenshot ts = (TakesScreenshot)driver;
		Thread.sleep(3000);
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./ScreenShot/Swiggy.png");
		//FileHandler.copy(src, dest);
		FileUtils.copyFile(src, dest);
		driver.quit();
	}
}
