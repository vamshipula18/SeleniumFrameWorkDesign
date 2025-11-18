package Vamshipula_01.Tests.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Vamshipula_01.Tests.AbstractComponent.AbstractComponent;

public class CartPage extends AbstractComponent{
	WebDriver driver;
	
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = ".cartSection h3")
	List<WebElement> CartProducts;
	
	@FindBy(css = ".totalRow button")
	WebElement CheckoutEle;
	
	By CartProducts1 = By.cssSelector(".cartSection h3");
	public Boolean verifycartProducts(String Productname)
	{
		waitForElementsToAppear(CartProducts1);
		Boolean match = CartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(Productname));
		return match;
	}
	
	public Checkoutpage goToCheckOut()
	{
		CheckoutEle.click();
		return new Checkoutpage(driver);
	}
	//List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
	//Boolean match = cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(Productname));
	//Assert.assertTrue(match);
	//driver.findElement(By.cssSelector(".totalRow button")).click();

}
