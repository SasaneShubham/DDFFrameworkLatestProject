package Module_2Order;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagLabCheckoutCompletePage {

	WebDriver driver;
	@FindBy(xpath="//div[@class='complete-text']") private WebElement getCompleteText;
	
	public SwagLabCheckoutCompletePage(WebDriver driver) {
		

     PageFactory.initElements(driver, this);
		driver=this.driver;
	}
	
	public String  getTextFromLastPage() {
		
		String text = getCompleteText.getText();
		System.out.println(text);
		return text;
	}
} 