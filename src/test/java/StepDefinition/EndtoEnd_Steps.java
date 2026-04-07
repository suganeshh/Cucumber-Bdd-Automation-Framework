package StepDefinition;

import org.openqa.selenium.WebDriver;

import Driver.DriverFactory;
import Pages.AddToCartPage;
import Pages.LoginPage;
import Pages.Logout;
import Pages.OrderConfirmPage;
import Pages.PaymentPage;
import Pages.SignUpPage;
import Pages.ViewProduct;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class EndtoEnd_Steps {
	
	WebDriver driver;
	SignUpPage signup;
	LoginPage login;
	ViewProduct view;
	OrderConfirmPage confirm;
	PaymentPage pay;
	
	@Given("User opens the ecommerce website")
	public void  launchBrowser() {
		driver= DriverFactory.getDriver();
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}

	@When("User signs up with valid details")
	public void user_signs_up_with_valid_details() throws InterruptedException {
		SignUpPage signn = new SignUpPage(driver);
		signn.SignPage("suganeshwaran@gmail.com","Qwer@123","Qwer@123");
	}

	@When("User login with username and password")
	public void user_login_with_username_and_password() throws InterruptedException {
		LoginPage Lpage = new LoginPage(driver);
		Lpage.login("suganeshwaran@gmail.com","Qwer@123");
	}

	@When("User view the product")
	public void user_view_the_product() {
		ViewProduct Search = new ViewProduct(driver);
		Search.view();
	}

	@When("User add the product to the cart")
	public void user_add_the_product_to_the_cart() throws InterruptedException {
		AddToCartPage addtocart = new AddToCartPage(driver);
		addtocart.Cart();
	}

	@When("User proceed to checkout")
	public void user_proceed_to_checkout() throws InterruptedException {
		OrderConfirmPage check = new OrderConfirmPage(driver);
		check.Checkout();	    
	}

	@When("User enter the payment details and confirmed order")
	public void user_enter_the_payment_details_and_confirmed_order() throws InterruptedException {
		PaymentPage pay = new PaymentPage(driver);
		pay.Payment();	    
	}

	@Then("User logout")
	public void user_logout() throws InterruptedException {
		Logout lout = new Logout(driver);
		lout.logout();	    
	}
}
