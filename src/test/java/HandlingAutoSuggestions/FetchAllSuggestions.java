package HandlingAutoSuggestions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchAllSuggestions {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		WebElement s = driver.findElement(By.name("q"));
		s.sendKeys("sel");
		Thread.sleep(3000);
		List<WebElement> sug = driver.findElements(By.xpath("//span[contains(text(),'sel')]"));
		for (WebElement webElement : sug) {
			System.out.println(webElement.getText());
		}
		Thread.sleep(3000);
		driver.quit();
	}
}