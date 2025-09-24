package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UsingExplicitWait {


	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://shoppersstack.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement Login = driver.findElement(By.id("loginBtn"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(Login));
		System.out.println(Login.getText());
		Login.click();
		if (wait.until(ExpectedConditions.titleContains("ShoppersStack | Login"))) {
			System.out.println("Got The Title");
		}else {
			System.out.println("Got The Title");
		}
		driver.findElement(By.id("Email")).sendKeys("Ram@123");
		driver.findElement(By.id("Password")).sendKeys("123321");
		WebElement button = driver.findElement(By.linkText("Login"));
		wait.until(ExpectedConditions.elementToBeClickable(button));
		System.out.println("Element is Clickable");
		button.click();
		Thread.sleep(3000);
		driver.quit();
	}
}