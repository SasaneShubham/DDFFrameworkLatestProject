package Module_1Login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagLabLoginPage {

	@FindBy(xpath="//input[@id='user-name']") private WebElement UN;//username
	@FindBy(xpath="//input[@id='password']") private WebElement Pass;//pass
	@FindBy(xpath="//input[@id='login-button']") private WebElement LgnBtn;//loginBtn
	@FindBy(xpath="//div[@class='error-message-container error']") private WebElement Error;//errorMsg
	
public WebDriver driver;
	
	public SwagLabLoginPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		driver=this.driver;
	}
	
	public void inpSwagLabLoginUN(String username) {
		UN.sendKeys(username);
	}
	
	public void inpSwagLabLoginPass(String password) {
		Pass.sendKeys(password);
	}
	
	public void clickSwagLabLoginBtn() {
		LgnBtn.click();
	}
}
