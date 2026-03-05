package tests;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductPage;

public class SauceTest extends  BaseTest {

	
	@Test
	public void testValidLogin() {
		LoginPage login=new LoginPage(driver);
		login.login("standard_user", "secret_sauce");
		Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));}
		
		@Test
		public void testAddProductToCart() {
			LoginPage login1=new LoginPage(driver);
			login1.login("standard_user", "secret_sauce");
			ProductPage product = new ProductPage(driver);
			product.addProduct();
			product.openCart();
			Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"));
			
		}

		@Test
		public void testCompleteCheckout() {
			LoginPage login1=new LoginPage(driver);
			login1.login("standard_user", "secret_sauce");
			ProductPage product = new ProductPage(driver);
			product.addProduct();
			product.openCart();
			CartPage cart= new CartPage(driver);
			cart.clickCheckOut();
			
			CheckoutPage checkout= new CheckoutPage(driver);
			checkout.enterDetails("John","Doe","560001");
			checkout.continueCheckout();
			checkout.finishCheckout();
			Assert.assertTrue(driver.getPageSource().contains("Thank you for your order"));
			
			
			
			
		}
		
		
	}

