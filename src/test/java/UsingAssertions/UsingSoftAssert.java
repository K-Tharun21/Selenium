package UsingAssertions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class UsingSoftAssert {

	@Test
	public void hardAssert() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.flipkart.com/");
		//using soft assert
		SoftAssert l = new SoftAssert(); 
	//	l.assertEquals(driver.getTitle(), "Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!");
//		l.assertNotEquals(driver.getTitle(), "Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!");
		l.assertNull(driver);
//		l.assertNotNull(driver);
//		l.assertTrue(driver.getTitle().contains("Online Shopping Site for Mobiles"));
//		l.assertFalse(driver.getTitle().contains(" Grocery, Lifestyle, Books & More. Best Offers!"));
		
//		l.assertAll();

		driver.quit();
	}
}