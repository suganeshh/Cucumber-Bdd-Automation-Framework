package Base;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BasePage {
	public static 	WebDriver getdriver() {
		
		WebDriver driver = new FirefoxDriver ();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		
		return driver;
		
	}
}
