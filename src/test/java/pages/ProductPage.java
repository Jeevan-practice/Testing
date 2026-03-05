package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class ProductPage {

	WebDriver driver;
	By addToCart=By.id("add-to-cart-sauce-labs-backpack");
	By cartIcon=By.className("shopping_cart_link");
	
	public  ProductPage(WebDriver driver) {
		this.driver=driver;
	}
	public void addProduct() {
		driver.findElement(addToCart).click();
		
		
	}
	public void openCart() {
		driver.findElement(cartIcon).click();
		
		
	}
}
