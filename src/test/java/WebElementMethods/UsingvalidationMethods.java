package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingvalidationMethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		WebElement s = driver.findElement(By.name("q"));
		if (s.isDisplayed()) {
			s.sendKeys("Mobiles");
		}else {
			System.out.println("Element is not displayed on the webpage");
		}
		WebElement b = driver.findElement(By.xpath("//button[@class=\"_2iLD__\"]"));
		if (b.isEnabled()) {
			b.click();
		}else {
			System.out.println("Element is not displayed on the webpage");
		}
		WebElement c = driver.findElement(By.xpath("//div[text()='Apple']/..//div[@class=\"_6i1qKy\"]"));
		c.click();
		Thread.sleep(3000);
		if (c.isSelected()) {
			System.out.println("Selected");
		}else {
			System.out.println("Not Selected");
		}
		driver.quit();
	}
}
