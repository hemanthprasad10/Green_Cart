package hemanth.PageObjects;



import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import hemanth.AbstractComponents.AbstractComponents;

public class ProductPage extends AbstractComponents{
	
	WebDriver driver;
	
	@FindBy(className="search-keyword")
	WebElement searchBox;
	
	@FindBy(xpath="//div[@class='product']")
	List<WebElement> productContainer;
	
	@FindBy(xpath="//div[@class='products']")
	WebElement productContainerMain;
	
	By productContainerLocator = By.xpath("//div[@class='product']");
	By productContainerEle = By.xpath(".//h4[@class='product-name']");
	By searchBoxLocator = By.className("search-keyword");
	By noResultLocator = By.xpath(".//div[@class='no-results']/h2");
	By incrementLocator = By.className("increment");
	By decrementLocator = By.className("decrement");
	By quantityLocator = By.className("quantity");
	
	public ProductPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void searchItems(String text) {
		searchBox.sendKeys(text);
	}
	
	public ArrayList<String> getAllProductsName() {
		ArrayList<String> allProductList= new ArrayList<String>();
		String productName = null;
		for(WebElement product :productContainer) {
		productName = product.findElement(productContainerEle).getText().split("-")[0].trim();
		allProductList.add(productName);
		}
		return allProductList;
	}
	
	public ArrayList<String> verifySearchedItems(String attribute, String text) {
		ArrayList<String> arrList = new ArrayList<String>();
		String productName = null;
		String noResultMsg = null;
		AttributeToBe(searchBoxLocator,attribute,text);
		
		if(productContainer.isEmpty()) {
			noResultMsg= productContainerMain.findElement(noResultLocator).getText();
			arrList.add(noResultMsg);
		} else {
			for(WebElement product :productContainer) {
			productName = product.findElement(productContainerEle).getText().split("-")[0].trim();
			arrList.add(productName);
			}
		}
		clearInput(searchBox);
		return arrList;
	}
	
	public void clearInput(WebElement ele) {
		ele.sendKeys(Keys.chord(Keys.CONTROL,"a"));
		ele.sendKeys(Keys.BACK_SPACE);
	}
	
	public ArrayList<String> getProductAfterInputClear(int size){
		clearInput(searchBox);
		waitTillExpectedSizereaches(productContainerLocator,size);
		ArrayList<String> productListAfterClear = getAllProductsName();
		return productListAfterClear;
	}
	
	public void IncreseQuantity(String text, int reqQuantity) {
		for(WebElement product : productContainer) {
			if(product.findElement(productContainerEle).getText().contains(text)) {
			for(int i=0;i<reqQuantity-1;i++) {
			product.findElement(incrementLocator).click();
			}
			}
		}
	}
	
	public void DecreseQuantity(String text, int decrementQuantity) {
		for(WebElement product : productContainer) {
			if(product.findElement(productContainerEle).getText().contains(text)) {
			for(int i=0;i<decrementQuantity;i++) {
			product.findElement(decrementLocator).click();
			}
			}
		}
	}
	
	public String getQuantity(String text) {
		String obtainedQuantity ="";
		for(WebElement product : productContainer) {
			if(product.findElement(productContainerEle).getText().contains(text)) {
			obtainedQuantity = product.findElement(quantityLocator).getAttribute("Value");
			}
		}
		return obtainedQuantity;
	}
	
	
	
}
