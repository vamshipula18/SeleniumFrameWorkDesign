package Vamshipula_01.Tests.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Vamshipula_01.Tests.AbstractComponent.AbstractComponent;

public class OrdersPage extends AbstractComponent {
	WebDriver driver;
	public OrdersPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "tr td:nth-child(3)")
	List<WebElement> ProductNames;
	
	By waiting = By.cssSelector("tr td:nth-child(3)");
	
	public Boolean verifyOrderDisplay(String productname)
	{
		waitForElementsToAppear(waiting);
		Boolean match = ProductNames.stream().anyMatch(product-> product.getText().equalsIgnoreCase(productname));
		/*ProductNames.stream()
	    .filter(product -> product.getText().equalsIgnoreCase(productname))
	    .forEach(product -> System.out.println(product.getText()));*/
		return match;
	}
	
}
