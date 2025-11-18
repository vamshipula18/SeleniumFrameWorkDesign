package Vamshipula_01.Tests.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Vamshipula_01.Tests.AbstractComponent.AbstractComponent;

public class ProductCatalogue extends AbstractComponent{
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	//List <WebElement> Products = driver.findElements(By.cssSelector(".mb-3"));
	
	@FindBy(css = ".mb-3")
	List<WebElement> Products;
	
	By productBy = By.cssSelector(".mb-3");
	By addTocart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");
	@FindBy(css = ".ng-animating")
	WebElement spinner;
	
	
	
	public List<WebElement> getProductList()
	{
		waitForElementToAppear(productBy);
		return Products;
	}
	
	public WebElement getProductByname(String Productname)
	{
		//WebElement prod = Products.stream().filter(product->
		//product.findElement(By.cssSelector("b")).getText().equals(Productname)).findFirst().orElse(null);
		
		
		WebElement prod = getProductList().stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(Productname)).findFirst().orElse(null);
		return prod;
	}
	
	public void addTocart(String ProductName)
	{
		WebElement prod = getProductByname(ProductName);
		prod.findElement(addTocart).click();
		waitForElementToAppear(toastMessage);
		waitForElementToDisappear(spinner);
		
		//prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		//animating
		//wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
	}
	
}
