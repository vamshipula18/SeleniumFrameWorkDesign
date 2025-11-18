package Vamshipula_01.Tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Vamshipula_01.Tests.TestComponents.BaseTest;
import Vamshipula_01.Tests.TestComponents.Retry;
import Vamshipula_01.Tests.pageobjects.CartPage;
import Vamshipula_01.Tests.pageobjects.ProductCatalogue;


public class ErrorValidationsTest extends BaseTest {
	@Test(groups= {"ErrorHandling"}, retryAnalyzer=Retry.class)
	public void loginErrorValidation() throws IOException, InterruptedException {
		//landingPage landingpage = launchApplication();  coming from baseTest, @BeforeMethod  that used method
		ProductCatalogue productcatalogue = landingpage.loginApplication("vamshipula1@gmail.com", "Ting@143");
		
		//div[aria-label='Incorrect email or password.']
		//.ng-tns-c4-5.ng-star-inserted.ng-trigger.ng-trigger-flyInOut.ngx-toastr.toast-error
		
		landingpage.getErrorMessage();
		Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());
		
	}
	
	@Test
	public void productErrorValidation()
	{
		String Productname = "IPHONE 13 PRO";
		ProductCatalogue productcatalogue = landingpage.loginApplication("vamshikrishnapula1@gmail.com", "King@143");
		List<WebElement>products = productcatalogue.getProductList();
		productcatalogue.addTocart(Productname);
		CartPage cartpage = productcatalogue.goToCart();
		Boolean match = cartpage.verifycartProducts(Productname);
		Assert.assertTrue(match);
	}

}
