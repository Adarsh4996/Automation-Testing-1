package ecommerceproject.AbstractComponents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import ecommerceproject.pageobjects.CardPage;
import ecommerceproject.pageobjects.OrderPage;


import java.time.Duration;

public class AbstractComponents {

    WebDriver driver;

    public AbstractComponents(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "[routerlink*='/dashboard/cart']")
    WebElement cardHeader;

    @FindBy(css= "[routerlink*='/dashboard/myorders']")
    WebElement orderHeader; 

    public void waitForElementToAppear(By findBy){
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
    }

      public void waitForWebElementToAppear(WebElement findBy){
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(findBy));
    }

    public CardPage goToCardPage(){
        cardHeader.click();
        CardPage cardpage = new CardPage(driver);
        return cardpage;

    }

     public OrderPage goToOrdersPage(){
        orderHeader.click();
        OrderPage OrderPage = new OrderPage(driver);
        return OrderPage;
    }

    public void waitForElementToDisappear(WebElement ele){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.invisibilityOf(ele));

    }

   
}
