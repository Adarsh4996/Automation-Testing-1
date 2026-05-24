package ecommerceproject.stepdefination;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import ecommerceproject.TestComponents.BaseTest;
import ecommerceproject.pageobjects.CardPage;
import ecommerceproject.pageobjects.ConfirmationPage;
import ecommerceproject.pageobjects.Loginpage;
import ecommerceproject.pageobjects.ProductCatalogue;
import ecommerceproject.pageobjects.checkoutPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinationImpl extends BaseTest {

    public Loginpage landingPage;
    public  ProductCatalogue productCatalogue;
    public ConfirmationPage confirmationPage;

    @Given("I landed on Ecommerce Page")
    public void I_landed_on_Ecommerce_page() throws IOException{
       landingPage= launchApplication();
    }

    @Given("^Logged in with username (.+) and password (.+)$")
    public void Logged_in_username_and_password(String username, String password){
     productCatalogue = landingPage.loginApplication(username, password);
    }
 
    @When("^I add product (.+) from Cart$")
    public void i_add_product_to_cart(String productName){
        List<WebElement> products = productCatalogue.getProductList();  
        productCatalogue.addProdctToCard(productName);
    }

    @And("^Checkout (.+) and submit the order$")
    public void checkout_and_submit_the_order(String productName){
        CardPage cartpage = productCatalogue.goToCardPage();

        Boolean match = cartpage.verifyingProductDisplay(productName);
        Assert.assertTrue(match);
        checkoutPage checkoutPage = cartpage.goToCheckOut();
        checkoutPage.selectCountry("India");
        confirmationPage = checkoutPage.submitOrder();
    }
 
    @Then("{string} message is displayed on ConfirmationPage")
    public void message_is_displayed_on_ConfirmationPage(String string){
        String confirmMessage = confirmationPage.getConfirmationMessage();
        confirmMessage.equalsIgnoreCase(string);
        driver.close();
    }

    @Then("{string} message is displayed")
    public void message_is_displayed(String expectedMessage) {

        Assert.assertEquals(expectedMessage, landingPage.getErrorMessage());
        driver.close();
    }

}
