package PomClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PomFbPage {
	
//Declare
	@FindBy(id="name")
	private WebElement Name;
	
	@FindBy(id="email")
	private WebElement Email;
	
	@FindBy(id="password")
	private WebElement Password;
	
	@FindBy(xpath="//button[text()='Register']")
	private WebElement Button;
	
//Initialization
	public PomFbPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
//Utilization
	public WebElement getName() {
		return Name;
	}

	public WebElement getEmail() {
		return Email;
	}

	public WebElement getPassword() {
		return Password;
	}
	
	public WebElement getButton() {
		return Button;
	}
}
