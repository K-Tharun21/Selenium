package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingGetterMethods {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement un = driver.findElement(By.xpath("//div[@class=\"_6ltj\"]/a"));
		System.out.println("Text :" +un.getText());
		System.out.println("TagName :" +un.getTagName());
		System.out.println("Attribute :" +un.getAttribute("id"));
		System.out.println("Size :" +un.getSize());
		System.out.println("Location :" +un.getLocation());
		System.out.println("Dimension :" +un.getRect().getDimension());
		System.out.println("Point :" +un.getRect().getPoint());
		System.out.println("CssValue :" +un.getCssValue("color"));
		driver.quit();
	}
}