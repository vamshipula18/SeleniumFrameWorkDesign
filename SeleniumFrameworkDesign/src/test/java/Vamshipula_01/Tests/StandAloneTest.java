package Vamshipula_01.Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import Vamshipula_01.Tests.TestComponents.BaseTest;
import Vamshipula_01.Tests.pageobjects.CartPage;
import Vamshipula_01.Tests.pageobjects.Checkoutpage;
import Vamshipula_01.Tests.pageobjects.ConfirmationPage;
import Vamshipula_01.Tests.pageobjects.OrdersPage;
import Vamshipula_01.Tests.pageobjects.ProductCatalogue;


public class StandAloneTest extends BaseTest {
	String Productname = "IPHONE 13 PRO";
	@Test(dataProvider = "getData", groups = {"purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException {
		//landingPage landingpage = launchApplication();  coming from baseTest, @BeforeMethod  that used method
		ProductCatalogue productcatalogue = landingpage.loginApplication(input.get("email"),input.get("password"));
		//		finding all the products wit common Web Element
	
		List<WebElement>products = productcatalogue.getProductList();
		
//		Using streams to loop
		productcatalogue.addTocart(input.get("product"));
		
		//opening Cart
		CartPage cartpage = productcatalogue.goToCart();
		//checking cart elements
		Boolean match = cartpage.verifycartProducts(input.get("product"));
		Assert.assertTrue(match);
		Checkoutpage checkoutpage = cartpage.goToCheckOut();	
		//CheckoutPage
		//selecting country
		checkoutpage.SelectCountry("india");
		ConfirmationPage confirmpage = checkoutpage.submitOrder();
		
		//Confirmation Page
		String message = confirmpage.getConfirmationmessage();
		Assert.assertTrue(message.equalsIgnoreCase("Thankyou For the Order."));
		//driver.close();
	}
	
	@Test(dataProvider = "getData")
	public void OrderHistory(HashMap<String,String>input)
	{
		ProductCatalogue productcatalogue = landingpage.loginApplication(input.get("email"),input.get("password"));
		OrdersPage orderpage = productcatalogue.goToOrdersPage();
		System.out.println(orderpage.verifyOrderDisplay(input.get("product")));
		Assert.assertTrue(orderpage.verifyOrderDisplay(input.get("product")));
	}
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//Vamshipula_01//Tests//data//PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}

}
