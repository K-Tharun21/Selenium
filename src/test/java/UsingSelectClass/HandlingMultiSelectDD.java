package UsingSelectClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingMultiSelectDD {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement d = driver.findElement(By.id("select-multiple-native"));
		Select ms = new Select(d);
		System.out.println("DropDown Is :" +ms.isMultiple());
		ms.selectByIndex(0);
		Thread.sleep(1000);
		ms.selectByValue("Mens Casual Premium Slim Fit T-Shirts ");
		Thread.sleep(1000);
		ms.selectByVisibleText("Mens Cotton Jacket...");
		Thread.sleep(1000);
		List<WebElement> options = ms.getOptions();
		System.out.println("Dropdown contains the following options:");
		for (WebElement option : options) {
			System.out.println(option.getText());
		}
		List<WebElement> option = ms.getAllSelectedOptions();
		System.out.println("Dropdown contains the all options 2:");
		for (WebElement webElement : option) {
			System.out.println(webElement.getText());	
		}
		System.out.println("Dropdown contains the first options 3:");
		System.out.println(ms.getFirstSelectedOption().getText());
		
		ms.deselectByIndex(0);
		
		ms.deselectByValue("Mens Casual Premium Slim Fit T-Shirts ");
		
		ms.deselectByVisibleText("Mens Cotton Jacket...");
		
		Thread.sleep(3000);
		
		ms.selectByIndex(0);
		Thread.sleep(1000);
		ms.selectByValue("Mens Casual Premium Slim Fit T-Shirts ");
		Thread.sleep(1000);
		ms.selectByVisibleText("Mens Cotton Jacket...");
		
		Thread.sleep(1000);
		
		ms.deselectAll();
		
		Thread.sleep(3000);
		
		ms.selectByIndex(0);
		Thread.sleep(1000);
		ms.selectByValue("Mens Casual Premium Slim Fit T-Shirts ");
		Thread.sleep(1000);
		ms.selectByVisibleText("Mens Cotton Jacket...");
		driver.findElement(By.xpath("//div[@class=\"flex flex-col gap-1\"]/.//button")).click();
		Thread.sleep(10000);

		driver.quit();
	}
}
