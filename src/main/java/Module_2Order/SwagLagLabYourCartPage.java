package Module_2Order;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagLagLabYourCartPage {

	@FindBy(xpath="//button[@name='checkout']") private WebElement checkout;
	
	WebDriver driver;
	public SwagLagLabYourCartPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		driver=this.driver;
	}
	
	public void clickCheckoutBtn() {
		checkout.click();
		
	}
	
	
}
