package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Registration_page {
	
	public WebDriver driver;
	
	@FindBy(xpath = "//li[@id='menu-item-1510']//a[@href='https://ecomgrove.in/register/']")WebElement register;
	@FindBy(id = "wpuf-user_fname")WebElement firstName ;
	@FindBy(id = "wpuf-user_lname")WebElement lastName;
	@FindBy(id = "wpuf-user_email")WebElement Email ;
	@FindBy(id = "wpuf-user_login")WebElement userName;
	@FindBy(id = "wpuf-user_pass1")WebElement password;
	@FindBy(id = "wpuf-user_pass2")WebElement confirmPassword;
	@FindBy(id = "wp-submit")WebElement regbutton;
	@FindBy(xpath = "//a[text()='Log out']")WebElement Logout;
	
	public Registration_page(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void click1() {
		register.click();
	}
	
	public void enter_firstname(String firstname) {
		firstName.sendKeys(firstname);
	}
	public void enter_lastname(String lastname) {
		lastName.sendKeys(lastname);
	}
	public void enter_email(String email) {
		Email.sendKeys(email);
	}
	public void user_name(String user) {
		userName.sendKeys(user);
	}
	public void enter_password(String pass) {
		password.sendKeys(pass);
	}
	public void confirm_Password(String confirmpass) {
		confirmPassword.sendKeys(confirmpass);
		
	}
	public void click2() {
		regbutton.click();
	}
	public void click3() {
		Logout.click();
	}

}
