package hemanth.TestComponents;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import hemanth.PageObjects.ProductPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	WebDriver driver;
	public ProductPage productPage;
	
	@BeforeMethod
	public void Initializedriver() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	public void loginToSite() {
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		productPage = new ProductPage(driver);
	}
	
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}
	
}
