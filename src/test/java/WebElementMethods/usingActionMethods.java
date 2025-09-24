package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class usingActionMethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement s = driver.findElement(By.name("q"));
		s.sendKeys("Mobile");
		s.clear();
		Thread.sleep(3000);
		s.sendKeys("Mobiles");
		s.submit();
		WebElement c = driver.findElement(By.id("As"));
		c.click();
		WebElement c1 = driver.findElement(By.id("Isc"));
		c1.click();
		WebElement c2 = driver.findElement(By.id("Sid"));
		c2.click();
		WebElement search = driver.findElement(By.xpath("//input[contains(@class,\"search-button\")]"));
		search.submit();
		Thread.sleep(3000);
		driver.quit();
	}
}