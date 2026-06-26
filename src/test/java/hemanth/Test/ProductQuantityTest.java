package hemanth.Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import hemanth.TestComponents.BaseTest;

public class ProductQuantityTest extends BaseTest{
	
	@Test
	public void increaseQuantityCheck(){
		String reqItem = "Tomato";
		int reqQuantity = 3;
		productPage.searchItems(reqItem);
		productPage.IncreseQuantity(reqItem,reqQuantity);
		String obtainedQuantity =productPage.getQuantity(reqItem);
		int actualQuantity = Integer.parseInt(obtainedQuantity);
		Assert.assertEquals(actualQuantity, reqQuantity);
	}
	
	@Test
	public void decreseQuantityCheck(){
		String reqItem = "Beans";
		int reqQuantity = 3;
		int decrementQuantity = 1;
		productPage.searchItems(reqItem);
		productPage.IncreseQuantity(reqItem,reqQuantity);
		productPage.DecreseQuantity(reqItem,decrementQuantity);
		String obtainedQuantity =productPage.getQuantity(reqItem);
		int actualQuantity = Integer.parseInt(obtainedQuantity);
		Assert.assertEquals(actualQuantity, reqQuantity-decrementQuantity);
	}
	
	@Test
	public void quantityShouldNotGoBelow1(){
		String reqItem = "Potato";
		int decrementQuantity = 3;
		productPage.searchItems(reqItem);
		productPage.DecreseQuantity(reqItem,decrementQuantity);
		String obtainedQuantity =productPage.getQuantity(reqItem);
		int actualQuantity = Integer.parseInt(obtainedQuantity);
		Assert.assertEquals(actualQuantity, 1);
	}
}
