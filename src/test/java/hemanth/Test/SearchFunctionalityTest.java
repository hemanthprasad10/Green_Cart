package hemanth.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.testng.Assert;
import org.testng.annotations.Test;

import hemanth.TestComponents.BaseTest;

public class SearchFunctionalityTest extends BaseTest{
	
	
	
	@Test
	public void SearchExistingProduct() {
		String reqitem = "Capsicum";
		productPage.searchItems(reqitem);
		ArrayList<String> productNames = productPage.verifySearchedItems("value",reqitem);
		for(String productName : productNames) {
		Assert.assertEquals(productName, reqitem);
		}
	}
	
	@Test
	public void SearchNonExistingProduct() {
		String reqitem = "xyz";
		productPage.searchItems(reqitem);
		ArrayList<String> noResultMsg = productPage.verifySearchedItems("value",reqitem);
		for(String msg : noResultMsg) {
		Assert.assertEquals(msg, "Sorry, no products matched your search!");
		}
	}
	
	@Test
	public void SearchWithPartialText() {
		String reqitem = "ca";
		ArrayList<String> allProductList = productPage.getAllProductsName();
		List<String> itemsList = allProductList.stream().filter(a->a.toLowerCase().contains(reqitem)).collect(Collectors.toList());
		productPage.searchItems(reqitem);
		ArrayList<String> productNames = productPage.verifySearchedItems("value",reqitem);
		Assert.assertTrue(productNames.containsAll(itemsList));
	}
	
	@Test
	public void ClearSearch() {
		ArrayList<String> allProductList = productPage.getAllProductsName();
		int countOfAllProduct = allProductList.size();
		String reqitem = "Tomato";
		productPage.searchItems(reqitem);
		ArrayList<String> productListAfterClear = productPage.getProductAfterInputClear(countOfAllProduct);
		Assert.assertTrue(productListAfterClear.containsAll(allProductList));
	}
}
