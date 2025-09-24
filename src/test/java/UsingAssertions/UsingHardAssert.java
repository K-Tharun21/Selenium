package UsingAssertions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UsingHardAssert {

	@Test
	public void hardAssert() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.facebook.com/");
		// Validate the webpage
		Assert.assertEquals(driver.getTitle(), "Facebook – log in or sign up");
//		Assert.assertNotEquals(driver.getTitle(), "Facebook – log in or sign up");
//		Assert.assertNull(driver);
///		Assert.assertNotNull(driver);
///		Assert.assertTrue(driver.getTitle().contains("Facebook – log in or sign up"));
//		Assert.assertFalse(driver.getTitle().contains("Facebook – log in or sign up"));
//		Assert.fail();
		driver.quit();
	}
}