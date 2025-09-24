package UsingActionClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlingMouseAction_ClickAndHold {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demoapps.qspiders.com/ui/clickHold?sublist=0");
		WebElement s = driver.findElement(By.id("circle"));
		Actions b = new Actions(driver);
		b.clickAndHold(s).perform();
		Thread.sleep(3000);
		b.release(s).perform();
		System.out.println(s.getText());
		driver.quit();
	}
}
