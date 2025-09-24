package UtilizingTakeScreenShot;


import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Task1 {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.flipkart.com/");
		Actions s = new Actions(driver);
		WebElement e = driver.findElement(By.xpath("//span[contains(text(),'Fa')]"));
		s.moveToElement(e).perform();
		WebElement kids = driver.findElement(By.xpath("//a[@class=\"_1BJVlg _11MZbx\"]"));
		s.moveToElement(kids).perform();
		WebElement select = driver.findElement(By.xpath("//a[contains(text(),'Boys & Girls Ethnic Wear')]"));
		s.click(select).perform();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement page = driver.findElement(By.className("nt6sNV JxFEK3 _48O0EI"));
		TakesScreenshot ts = (TakesScreenshot)page;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./ScreenShot/Task.png");
		FileUtils.copyFile(src, dest);
		List<WebElement> sug = driver.findElements(By.xpath("//span[contains(text(),'sel')]"));
		for (WebElement webElement : sug) {
			System.out.println(webElement.getText());
		}
		Thread.sleep(3000);
	}
}
