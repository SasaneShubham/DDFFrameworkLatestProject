package Module_1Login;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Module_2SwagLabHomePage {

	@FindBy(xpath="//div[text()='Swag Labs']") private WebElement logoText;
	@FindBy(xpath="(//button[@type='button'])[1]") private WebElement menuBtn;
	@FindBy(xpath="//div[text()='Sauce Labs Onesie']") private WebElement onesieProductName;
	@FindBy(xpath="(//div[@data-test='inventory-item-price'])[5]") private WebElement onesieProductPrice;
    @FindBy(xpath="//div[@class='inventory_item_name ']") private List<WebElement> allProductName;
    @FindBy(xpath="//div[@class='inventory_item_price']") private List<WebElement> allProductPrice;
    @FindBy(xpath="(//button[text()='Add to cart'])[1]") private WebElement addToCartBtn;
    @FindBy(xpath="//a[@class='shopping_cart_link']") private WebElement cartLink;
    
    public WebDriver driver;
    
    public Module_2SwagLabHomePage(WebDriver driver) {
    	
    	PageFactory.initElements(driver, this);
    	
    	driver=this.driver;
    }
    
    public String getSwagLabHomePageLogo() {
    	
    	String value = logoText.getText();
    	return value;
    }
    
    public void clickMenuBtn() {
    	
    	menuBtn.click();
    }
	
    public String getOnesieProdName() {
    	
    	String prodName = onesieProductName.getText();
    	return prodName;
    
    }
    
    public double getOnesieProdPrice() {
    	
    	String prodPrice = onesieProductPrice.getText();
    	String pro = prodPrice.substring(1);
    	
    	double pp = Double.parseDouble(pro);
    	return pp;
    	
    	
    	
    }
    
    public int getallProductNameSize() {
    	
    	int size = allProductName.size();
    	return size;
    }
    public double getallProductPriceSize() {
    	double totalprice=0;
    	
    	for(WebElement price:allProductPrice) {
    		
    		String p = price.getText();
    		String PP = p.substring(1);
    		 
    	    double priceIndouble = Double.parseDouble(PP);
    	    totalprice=totalprice+priceIndouble;
    		 
    	}
    	System.out.println(totalprice);
    	
    	return totalprice;
    	
    }
    
    public void clickAddToCartBtn() {
    	addToCartBtn.click();
    	
    }
    
    public void clickOnCartLink() {
    	cartLink.click();
    	
    }
    
   
    
    
	
			
 
	
}
