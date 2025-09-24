package HandlingPopups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingHiddenVisionPopUps {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.makemytrip.com/");
		driver.findElement(By.xpath("//span[@class=\"commonModal__close\"]")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[contains(text(),'From')]")).click();
		WebElement s = driver.findElement(By.xpath("//input[@class=\"react-autosuggest__input react-autosuggest__input--open\"]"));
		s.sendKeys("Hyd");
		Thread.sleep(2000);
		driver.findElement(By.id("react-autowhatever-1-section-0-item-0")).click();
		driver.findElement(By.id("toCity")).click();
		Thread.sleep(3000);
		driver.findElement(By.className("react-autosuggest__input react-autosuggest__input--open")).sendKeys("Delhi");
		Thread.sleep(2000);
		driver.findElement(By.id("[id=\"react-autowhatever-1-section-0-item-0\"]")).click();
		Thread.sleep(2000);
		
	}
}

