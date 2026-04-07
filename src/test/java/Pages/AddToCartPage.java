package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddToCartPage {

	WebDriver driver;
	
	
	public  AddToCartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	
	
	@FindBy(xpath="//button[contains(.,'Add to Cart')]")
	WebElement addtocart;
	
	
	public void Cart() throws InterruptedException {
		Thread.sleep(3000);
		addtocart.click();
	}
}



