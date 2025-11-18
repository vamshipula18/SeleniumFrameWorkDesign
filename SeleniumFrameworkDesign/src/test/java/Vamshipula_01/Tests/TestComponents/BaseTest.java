package Vamshipula_01.Tests.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


import Vamshipula_01.Tests.pageobjects.landingPage;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class BaseTest {
	public WebDriver driver;
	public landingPage landingpage;

	public WebDriver initializeDriver() throws IOException
	{
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(
		        System.getProperty("user.dir") +
		        "/src/test/java/Vamshipula_01/Tests/Resources/GlobalData.properties"
		);

		prop.load(fis);
		//Ternary Operator
		String browserName = System.getProperty("browser")!=null ? System.getProperty("browser"):prop.getProperty("browser");
		if(browserName.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
		}
		
		else if(browserName.equalsIgnoreCase("edge"))
		{
			//driver = new ChromeDriver();
			driver = new EdgeDriver();
			System.out.println("Edge Browser");
		}
		
		else if(browserName.equalsIgnoreCase("firefox"))
		{
			//driver = new ChromeDriver();
			driver = new FirefoxDriver();
			System.out.println("Firefox");
		}
		//driver.get("https://rahulshettyacademy.com/client");
		//driver.manage().window().maximize();
		return driver;
	}
	
	public List<HashMap<String, String>> getJsonDataToMap(String filepath) throws IOException
	{
		//read Json to String
		String jsonContent = FileUtils.readFileToString(new File(filepath), StandardCharsets.UTF_8);
		//String to HashMap  --> Jackson Databind
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){});
		return data;
		
	}
	
	/*public String getScreenShot(String testCaseName, WebDriver driver) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot)driver;
		//captures screenshot and stores it as a temporary file in memory, outputtype.FILE save as a file object
		File source = ts.getScreenshotAs(OutputType.FILE);
		//creates a target file for saving screenshot
		File file = new File(System.getProperty("user.dir")+"//reports"+testCaseName+".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir")+"//reports"+testCaseName+".png";	
	}*/
	public String getScreenShot(String testCaseName, WebDriver driver) throws IOException {
	    TakesScreenshot ts = (TakesScreenshot) driver;
	    File source = ts.getScreenshotAs(OutputType.FILE);

	    // Create 'reports' folder if it doesn't exist
	    String reportsDir = System.getProperty("user.dir") + File.separator + "reports";
	    File dir = new File(reportsDir);
	    if (!dir.exists()) {
	        dir.mkdirs();
	    }

	    // Proper path with slash between folder and filename
	    String destinationPath = reportsDir + File.separator + testCaseName + ".png";
	    FileUtils.copyFile(source, new File(destinationPath));
	    return destinationPath;
	}

	
	@BeforeMethod(alwaysRun=true)
	public landingPage launchApplication() throws IOException
	{
		driver = initializeDriver();
		landingpage = new landingPage(driver);
		landingpage.goTo();
		return landingpage;
	}
	
	 @AfterMethod(alwaysRun = true)
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	 /*@AfterMethod

		This TestNG annotation tells TestNG to run this method after every @Test method in your class.
		So, once each test case finishes (pass or fail), this tearDown() runs automatically.
		🔹 alwaysRun = true
		Ensures tearDown() runs even if the test fails, is skipped, or throws an exception.
		This guarantees cleanup always happens — no leftover browser sessions.
		🔹 if (driver != null)
		A safety check to make sure that driver was actually initialized before trying to quit.
		Prevents a NullPointerException if, for example, the test failed before driver was set up.
		🔹 driver.quit()
		Closes all browser windows opened by that WebDriver instance.
		Ends the browser session completely (unlike driver.close(), which closes only the current tab).
		Frees system resources (important when running multiple tests).*/
}
