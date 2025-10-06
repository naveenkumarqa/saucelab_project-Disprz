package testCase;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ProductsPage;
import utils.baseClass;

public class TestClass extends baseClass {

	LoginPage lp;
	ProductsPage pp;

	@BeforeClass
	public void setUp() {
		launchURL("https://www.saucedemo.com/v1/index.html");		
	}


	@Test
	public void addProducts() throws InterruptedException {

		lp = new LoginPage(driver);
		lp.login("standard_user","secret_sauce");
		
		pp = new ProductsPage(driver);
		Assert.assertTrue(pp.isProductPage(), "Login not successful");
		System.out.println("Login success");
		
		pp.addLowestPricedProd();
		System.out.println("Lowest price product added");
		pp.addHighestPriceProd();
		System.out.println("Highest price product added");
		
		String cartCount = pp.getCartCount();
		Assert.assertEquals(cartCount,"2","Cart count mismatch");
		System.out.println("Cart updated");
	}

	@AfterClass
	public void tearDown() {
		quitDriver();		
	}
}
