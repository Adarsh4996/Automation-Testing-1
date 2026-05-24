package ecommerceproject.pageobjects;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import ecommerceproject.AbstractComponents.AbstractComponents;


public class CardPage extends AbstractComponents {
  
    WebDriver driver;

    @FindBy(css=".totalRow button")
    WebElement checkoutEle;

    @FindBy(css=".cartSection h3")
    private List<WebElement> cardProducts;
    
    public CardPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public Boolean verifyingProductDisplay(String productName){
        Boolean match = cardProducts.stream().anyMatch(product -> product.getText().equalsIgnoreCase(productName));
        return match;
    }

    public checkoutPage goToCheckOut(){
        checkoutEle.click();
        return new checkoutPage(driver);    
    }
}
