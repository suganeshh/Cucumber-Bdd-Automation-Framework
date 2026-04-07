package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PaymentPage {

	
	WebDriver driver;
	
	public PaymentPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	
	@FindBy(xpath="//input[@placeholder=\"Select Country\"]")
	WebElement country;
	
	@FindBy(xpath="//button//span[normalize-space()='India']")
	WebElement select;
	
	@FindBy(xpath="//a[contains(text(),'Place Order')]")
	WebElement place; 
	
	public void Payment() throws InterruptedException {
		
		country.sendKeys("India");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(select)).click();
		Thread.sleep(4000);
		place.click();
		
	}
}
