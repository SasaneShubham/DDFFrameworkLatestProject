package Module_2Order;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagLagLabCheckoutInfoPage {

	WebDriver driver;
	
	@FindBy(xpath="//input[@name='firstName']") private WebElement FN;
	@FindBy(xpath="//input[@name='lastName']") private WebElement LN;
	@FindBy(xpath="//input[@name='postalCode']") private WebElement PostalCode;
	@FindBy(xpath="//input[@id='continue']") private WebElement contBtn;
	
	
	public SwagLagLabCheckoutInfoPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		driver=this.driver;
	}
	
	public void inpfirstName(String FirstName) {
		
		FN.sendKeys(FirstName);
	}
	

	public void inpLastName(String LastName) {
		
		LN.sendKeys(LastName);
	}
	
    public void inpPostalCode(String PostalCode1) {
		
    	PostalCode.sendKeys(PostalCode1);
	}
    
    public void clickContBtn() {
  		
    	contBtn.click();
	}
    
	
	
	
	
}
