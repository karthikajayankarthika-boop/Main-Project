package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Product {
	
	public WebDriver driver;
	
	@FindBy(xpath = "//a[text()='Rings']")WebElement Rings;
	@FindBy(xpath = "//h2[text()='4pcs Shell Jewellery For Women']")WebElement Item;
	
	
	public Product(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void click() {
		Rings.click();
		
	}
	public void click1() {
		Item.click();	
	}

}
