package Module_2Order;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagLabCheckoutOverview {

	WebDriver driver;
	
	@FindBy(xpath="//button[text()='Finish']") private WebElement finishBtn;
	
	public SwagLabCheckoutOverview(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		driver=this.driver;
	}
	
	public void clickfinishBtn() {
		
		finishBtn.click();
	}
}
