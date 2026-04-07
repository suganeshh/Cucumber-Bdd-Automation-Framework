package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignUpPage {
	WebDriver  driver;
	
	public SignUpPage(WebDriver driver) {
		
		this.driver= driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="(//a[text()='Register'])[1]")
	WebElement register; 
	
	@FindBy(id="firstName")
	WebElement fname;
	
	@FindBy(id="lastName")
	WebElement lname;
	
	@FindBy(id="userEmail")
	WebElement email;
	
	@FindBy(id="userMobile")
	WebElement mobile;
	
	@FindBy(xpath="//option[text()='Student']")
	WebElement occu;
	
	@FindBy(xpath="//input[@value=\"Male\"]")
	WebElement gender;
	
	@FindBy(id="userPassword")
	WebElement pass;
	
	@FindBy(id="confirmPassword")
	WebElement cpass;
	
	@FindBy(xpath="//input[@type=\"checkbox\"]")
	WebElement cfirm;
	
	@FindBy(id="login")
	WebElement regis;
	
	public void SignPage (String mail ,String pass1,String cpass1) throws InterruptedException{
		register.click();
		fname.sendKeys("Suganesh");
		lname.sendKeys("Waran");
		email.sendKeys(mail);
		mobile.sendKeys("9677855848");
		occu.click();
		gender.click();
		pass.sendKeys(pass1);
		cpass.sendKeys(cpass1);
		cfirm.click();
		Thread.sleep(3000);
		regis.click();
		
	}
	
	
	
}
