package ecommerceproject.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import ecommerceproject.AbstractComponents.AbstractComponents;

public class checkoutPage extends AbstractComponents{

    WebDriver driver;

    public checkoutPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css=(".action__submit"))
    WebElement submit;

    @FindBy(css=(".form-group input"))
    WebElement country;

    @FindBy(css=(".ta-item:nth-of-type(2)"))
    WebElement selectCountyName;

    By results = By.cssSelector(".ta-results");

    public void selectCountry(String countryName){
        Actions a = new Actions(driver);
        a.sendKeys(country, countryName).build().perform();

       waitForElementToAppear(results);
       selectCountyName.click();
    }

    public ConfirmationPage submitOrder(){
        submit.click();
        return new ConfirmationPage(driver);
    }
}
