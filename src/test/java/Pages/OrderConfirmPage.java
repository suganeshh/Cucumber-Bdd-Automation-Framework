package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderConfirmPage {

	
	WebDriver driver;
	
	
	public OrderConfirmPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	@FindBy(xpath="(//button[contains(.,'Cart')])[1]")
	WebElement cart;
	@FindBy(xpath="//button[contains(.,'Checkout')]")
	WebElement checkout;
	
	public void Checkout() throws InterruptedException {
		cart.click();
		Thread.sleep(3000);
		checkout.click();
	}
}
