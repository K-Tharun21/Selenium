package UsingSelectClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class HandlingSingleSelectDD {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.amazon.in/");
		WebElement dd = driver.findElement(By.id("searchDropdownBox"));
		Select s = new Select(dd);
		s.selectByIndex(8);
		Thread.sleep(3000);
		s.selectByValue("search-alias=mobile-apps");
		Thread.sleep(3000);
		s.selectByVisibleText("Apps & Games");
		Thread.sleep(3000);
		List<WebElement> options = s.getOptions();
		System.out.println("Dropdown contains the following options:");
		for (WebElement option : options) {
			System.out.println(option.getText());
		}
		List<WebElement> Option = s.getAllSelectedOptions();
		for (WebElement SelectedOption : Option) {
		System.out.println(SelectedOption.getText());
		
		System.out.println(s.getFirstSelectedOption().getText());
		System.out.println(s.isMultiple());
		driver.quit();
	}
}
}