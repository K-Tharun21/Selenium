package HandlingPopups;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class Task {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		driver.get("https://shoppersstack.com/");
		
		WebElement d = driver.findElement(By.id("kids"));
		Actions s = new Actions(driver);
		s.moveToElement(d).perform();
		Thread.sleep(2000);
		s.click(driver.findElement(By.xpath("//a[contains(text(),'T-Shirts')]"))).perform();
		Thread.sleep(2000);
		s.click(driver.findElement(By.xpath("//span[contains(text(),'us polo kids ')]"))).perform();
		Thread.sleep(2000);
		s.click(driver.findElement(By.name("compare"))).perform();
		Thread.sleep(2000);
		
	}
}
