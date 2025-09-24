package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingSVGTagsTask1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//button[contains(text(),'Quick Start')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//section[contains(text(),'Link')]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[contains(text(),'Men')]")).click();
		Thread.sleep(1000);
		WebElement price=driver.findElement(By.xpath("//h2[contains(text(),'Suits')]/following-sibling::p[contains(text(),'Price')]"));
		System.out.println(price.getText());
		Thread.sleep(1000); 
		driver.quit();		
	}
}