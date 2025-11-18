package Vamshipula_01.Tests.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Vamshipula_01.Tests.AbstractComponent.AbstractComponent;

public class Checkoutpage extends AbstractComponent {

	WebDriver driver;
	public Checkoutpage(WebDriver driver) 
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "input[placeholder='Select Country']")
	WebElement country;
	
	By results = By.cssSelector(".ta-results");
	
	@FindBy(xpath = "(//button[@type='button'])[2]")
	WebElement selectcountry;
	
	@FindBy(css = ".action__submit")
	WebElement submit;
	
	/*Actions a = new Actions(driver);
	a.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")),"india").build().perform();
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
	
	driver.findElement(By.cssSelector(".action__submit")).click();*/
	public void  SelectCountry(String CountryName)
	{
		Actions a = new Actions(driver);
		a.sendKeys(country, CountryName).build().perform();
		waitForElementToAppear(results);
		selectcountry.click();
	}
	
	public ConfirmationPage submitOrder()
	{
		submit.click();
		return new ConfirmationPage(driver);
	}
	

}
