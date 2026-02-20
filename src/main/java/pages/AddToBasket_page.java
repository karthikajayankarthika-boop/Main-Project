package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddToBasket_page {
	
	public WebDriver driver;	
	
	@FindBy(xpath = "//button[@class='single_add_to_cart_button button alt added']")WebElement AddToCart;
	@FindBy(xpath = "//i[@class='astra-icon ast-icon-shopping-basket ']")WebElement ViewBasket;
	@FindBy(xpath = "//span[@class='ahfb-svg-iconset ast-inline-flex']")WebElement Remove;
	@FindBy(xpath = "//li[@id='menu-item-1095']//child::a")WebElement Home ;
	
	public AddToBasket_page(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);	
	}
	
	public void click() throws InterruptedException {
		Thread.sleep(2000);
		JavascriptExecutor js=(JavascriptExecutor)driver;
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		js.executeScript("window.scrollBy(100,100)");
		
		Thread.sleep(3000);
		wait.until(ExpectedConditions.elementToBeClickable(AddToCart));
		AddToCart.click();
	}
	
	public void click1() throws InterruptedException {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		Thread.sleep(3000);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//i[@class='astra-icon ast-icon-shopping-basket ']")));
		ViewBasket.click();	
	}
	public void click2() {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='ahfb-svg-iconset ast-inline-flex']")));
		Remove.click();
	}
	public void click3() {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[@id='menu-item-1095']//child::a")));	
		Home.click();
	}
	
	
}
