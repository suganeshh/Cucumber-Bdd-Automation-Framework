package Test;

import org.openqa.selenium.WebDriver;
import Base.BasePage;
import Pages.AddToCartPage;
import Pages.LoginPage;
import Pages.Logout;
import Pages.OrderConfirmPage;
import Pages.PaymentPage;
import Pages.ViewProduct;
import Pages.SignUpPage;

public class LoginTest {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver =BasePage.getdriver();
	
	SignUpPage signn = new SignUpPage(driver);
	signn.SignPage("Tamilpriya@gmail.com","Qwer@123","Qwer@123");
	
	LoginPage Lpage = new LoginPage(driver);
	Lpage.login("Tamilpriya@gmail.com","Qwer@123");
	
	ViewProduct Search = new ViewProduct(driver);
	Search.view();
	
	AddToCartPage addtocart = new AddToCartPage(driver);
	addtocart.Cart();
	
	OrderConfirmPage check = new OrderConfirmPage(driver);
	check.Checkout();
	
	PaymentPage pay = new PaymentPage(driver);
	pay.Payment();
	
	Logout lout = new Logout(driver);
	lout.logout();
	
}
}
