package ecommerceproject;

import static org.junit.Assert.assertEquals;

import java.io.IOException;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;
import ecommerceproject.TestComponents.BaseTest;
import ecommerceproject.pageobjects.CardPage;
import ecommerceproject.pageobjects.ConfirmationPage;
import ecommerceproject.pageobjects.Loginpage;
import ecommerceproject.pageobjects.ProductCatalogue;
import ecommerceproject.pageobjects.checkoutPage;
import ecommerceproject.TestComponents.Retry;

public class ErrorValidations extends BaseTest { 

   @Test(groups = {"ErrorHandling"}, retryAnalyzer = Retry.class)
    public void LoginErrorValidation() throws IOException, InterruptedException {

        String productName = "ZARA COAT 3";
        landingPage.loginApplication("agaikwad@gmail.com", "Sushant@1");
        Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
        
    }

    @Test
    public void ProductErrorValidation() throws IOException, InterruptedException {

        String productName = "ZARA COAT 3";

        ProductCatalogue productCatalogue = landingPage.loginApplication("susgaikwad@gmail.com", "Sushant@1");

        List<WebElement> products = productCatalogue.getProductList();
        productCatalogue.addProdctToCard(productName);

        CardPage cardpage = productCatalogue.goToCardPage();

        Boolean match = cardpage.verifyingProductDisplay("ZARA COAT 33");

        Assert.assertFalse(match);
        
    }

}