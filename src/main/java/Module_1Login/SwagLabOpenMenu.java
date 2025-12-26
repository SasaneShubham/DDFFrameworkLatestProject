package Module_1Login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagLabOpenMenu {

	WebDriver driver;
	@FindBy(xpath="(//button[@type='button'])[1]") private WebElement menubtn;
	@FindBy(xpath="//nav[@class='bm-item-list']//a[3]") private WebElement logout;
	
	public SwagLabOpenMenu (WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		driver=this.driver;
		
	}
	
	public void clickOnMenuBtn() {
		
		menubtn.click();
	}
    public void clickOnLogoutBtn() {
		
    	logout.click();
	}
	
	
}
