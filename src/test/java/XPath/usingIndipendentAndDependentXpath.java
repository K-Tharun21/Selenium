package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class usingIndipendentAndDependentXpath {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("Toys"+Keys.ENTER);
		WebElement price = driver.findElement(By.xpath("//a[contains(text(),\"KOBBET pack\")]/../a[@class=\"DMMoT0\"]/div/div[@class=\"Nx9bqj\"]"));
		System.out.println(price.getText());
		Thread.sleep(3000);
		driver.quit();
	}
}

