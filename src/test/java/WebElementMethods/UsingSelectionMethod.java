package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingSelectionMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement s = driver.findElement(By.id("pollanswers-1"));
		Thread.sleep(3000);
		s.click();
		Thread.sleep(3000);
		if (s.isSelected()) {
			System.out.println("Selected");
		}else {
			System.out.println("Not Selected");
		}
		driver.quit();
	}
}