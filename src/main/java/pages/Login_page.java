package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_page {
	
	public WebDriver driver;
	
	@FindBy(xpath = "//li[@id='menu-item-1511']//a[text()='Login']")WebElement Login;
	@FindBy(id = "wpuf-user_login")WebElement Email;
	@FindBy(id = "wpuf-user_pass")WebElement password;
	@FindBy(id = "wp-submit")WebElement Logbutton;
	
	public Login_page(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void click() {
		Login.click();
	}
	
	public void enter_email(String email) {
		Email.sendKeys(email);
	}
	
	public void enter_password(String pass) {
		password.sendKeys(pass);
	}
	public void click1() {
		Logbutton.click();
	}

}
