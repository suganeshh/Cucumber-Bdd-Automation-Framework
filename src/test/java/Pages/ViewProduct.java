package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ViewProduct {

	WebDriver driver;
	

public ViewProduct(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements( driver,this);
}


@FindBy(xpath="(//button[contains(.,'View')])[1]")
WebElement view;


public void view() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	wait.until(ExpectedConditions.elementToBeClickable(view)).click();

}
}
