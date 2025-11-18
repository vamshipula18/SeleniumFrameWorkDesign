package Vamshipula_01.Tests.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Vamshipula_01.Tests.AbstractComponent.AbstractComponent;

public class ConfirmationPage extends AbstractComponent {
	WebDriver driver;

	public ConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}

	By waitMessage = By.xpath("//h1[normalize-space()='Thankyou for the order.']");
	@FindBy(xpath = "//h1[normalize-space()='Thankyou for the order.']")
	WebElement message;
	
	public String getConfirmationmessage()
	{
		waitForElementToAppear(waitMessage);
		String confirmmessage = message.getText();
		return confirmmessage;
	}
	/*wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[normalize-space()='Thankyou for the order.']")));
	String confirmmessage = driver.findElement(By.xpath("//h1[normalize-space()='Thankyou for the order.']")).getText();
	Assert.assertTrue(confirmmessage.equalsIgnoreCase("Thankyou For the Order."));*/
	
}
