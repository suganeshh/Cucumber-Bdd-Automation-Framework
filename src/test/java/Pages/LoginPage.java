package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
WebDriver driver;

public LoginPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements( driver,this);
}
		
	@FindBy(xpath="//button[contains(.,'Login')]")
	WebElement logbtn;
	@FindBy(id="userEmail")
	WebElement email;
	
	@FindBy(id="userPassword")
	WebElement Password;

	
	@FindBy(id="login")
	WebElement Submit;
	
	
	public void login (String mail,String pass) throws InterruptedException{
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(logbtn)).click();
		email.sendKeys(mail);
		Password.sendKeys(pass);
		Thread.sleep(3000);
		Submit.click();
		Thread.sleep(2000);
		
	}

}


