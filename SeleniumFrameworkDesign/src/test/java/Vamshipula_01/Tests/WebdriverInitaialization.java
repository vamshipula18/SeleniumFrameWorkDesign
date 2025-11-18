package Vamshipula_01.Tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


public class WebdriverInitaialization {
	public static void main(String[] args) {
		String Productname = "IPHONE 13 PRO";
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/client");
		driver.manage().window().maximize();
		driver.findElement(By.id("userEmail")).sendKeys("vamshikrishnapula1@gmail.com");
		driver.findElement(By.xpath("//input[@id='userPassword']")).sendKeys("King@143");
		driver.findElement(By.cssSelector("#login")).click();
//		finding all the products wit common Web Element
		
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		System.out.println((products));
		
//		Using streams to loop
		WebElement prod = products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(Productname)).findFirst().orElse(null);
		//adding to cart
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		//animating
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		//Opening cart by clicking on it
		driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
		//checking cart elements
		
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean match = cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(Productname));
		Assert.assertTrue(match);
		driver.findElement(By.cssSelector(".totalRow button")).click();
		
		//selecting country
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")),"india").build().perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElement(By.xpath("(//button[@type='button'])[2]")).click();
		driver.findElement(By.cssSelector(".action__submit")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[normalize-space()='Thankyou for the order.']")));
		String confirmmessage = driver.findElement(By.xpath("//h1[normalize-space()='Thankyou for the order.']")).getText();
		Assert.assertTrue(confirmmessage.equalsIgnoreCase("Thankyou For the Order."));
		driver.quit();
	}

}
