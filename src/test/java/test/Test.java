package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.Base;
import pages.AddToBasket_page;
import pages.Login_page;
import pages.Product;
import pages.Registration_page;
import pages.Title_Verify;

public class Test extends Base {
	
	@org.testng.annotations.Test(priority =0)
	public void Titletest() {

		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Title_Verify t = new Title_Verify(driver);
		String title=t.getPageTitle();
        Assert.assertEquals(t.getPageTitle(), "Home - ecomgrove.in");
	
	}
	
	@org.testng.annotations.Test(priority = 1)
	public void Registertest() {
		
		Registration_page r = new Registration_page(driver);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		r.click1();
		r.enter_firstname("Karthika");
		r.enter_lastname("Jayan");
		r.enter_email("karthika10@gmail.com");
		r.user_name("Karthika10");
		r.enter_password("2345678");
		r.confirm_Password("2345678");
		r.click2();
		r.click3();
	}
	
	@org.testng.annotations.Test(priority = 2)
	public void Logtest() {
		
		Login_page l = new Login_page(driver);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		l.click();
		l.enter_email("karthika10@gmail.com");
		l.enter_password("2345678");
		l.click1();		
	}
	
	@org.testng.annotations.Test(priority = 3)
	public void Producttest() {
		
		Product p =new Product(driver);
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		p.click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='4pcs Shell Jewellery For Women']")));
		p.click1();

	}
	
	@org.testng.annotations.Test(priority = 4)
	public void AddtoBasketTest() throws InterruptedException {
		
		AddToBasket_page b=new AddToBasket_page(driver);
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				
		js.executeScript("window.scrollBy(80,100)");
		WebElement addToCartbtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='single_add_to_cart_button button alt added']")));
		addToCartbtn.click();				
		b.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//i[@class='astra-icon ast-icon-shopping-basket ']")));
        b.click1();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='ahfb-svg-iconset ast-inline-flex']")));
		b.click2();
		b.click3();
	  }
		
		
	}	

