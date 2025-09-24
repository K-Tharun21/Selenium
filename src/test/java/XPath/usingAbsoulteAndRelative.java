package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class usingAbsoulteAndRelative {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/THARUN/Desktop/SampleWebPage.html");
		Thread.sleep(3000);
		WebElement un = driver.findElement(By.xpath("./html/body/input[1]"));
		un.sendKeys("Ram");
		WebElement pass = driver.findElement(By.xpath("./html/body/input[2]"));
		pass.sendKeys("123");
		WebElement FP = driver.findElement(By.xpath("//a"));
		FP.click();
		driver.quit();
	}
}