package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Title_Verify {
	
	 WebDriver driver; 
	 
	 public Title_Verify(WebDriver driver) { 
	   this.driver = driver;
	   PageFactory.initElements(driver, this);
	    	
	    }

	 public String getPageTitle() { 
	   return driver.getTitle(); 
	    }

}
