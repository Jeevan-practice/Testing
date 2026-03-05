package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class CheckoutPage {

	WebDriver driver;
	By firstName=By.id("first-name");
	By lastName=By.id("last-name");
	By postalCode=By.id("postal-code");
	By continueBtn=By.id("continue");
	By finishBtn=By.id("finish");
	
	public void enterDetails(String f, String l, String p) {
		driver.findElement(firstName).sendKeys(f);
		driver.findElement(lastName).sendKeys(l);
		driver.findElement(postalCode).sendKeys(p);
	}
	
	public CheckoutPage(WebDriver driver) {
		this.driver=driver;
	}
	public void finishCheckout() {
		driver.findElement(finishBtn).click();
		
		
	}
	public void continueCheckout() {
		driver.findElement(continueBtn).click();
		
		
	}
}
