package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class CartPage {

	WebDriver driver;
	By checkoutBtn=By.id("checkout");
	
	
	public CartPage(WebDriver driver) {
		this.driver=driver;
	}
	public void clickCheckOut() {
		driver.findElement(checkoutBtn).click();}
		
		
	
}
