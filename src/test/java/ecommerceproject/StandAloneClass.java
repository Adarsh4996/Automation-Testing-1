package ecommerceproject;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import org.openqa.selenium.WebElement;

import ecommerceproject.TestComponents.BaseTest;
import ecommerceproject.pageobjects.CardPage;
import ecommerceproject.pageobjects.ConfirmationPage;
import ecommerceproject.pageobjects.Loginpage;
import ecommerceproject.pageobjects.OrderPage;
import ecommerceproject.pageobjects.ProductCatalogue;
import ecommerceproject.pageobjects.checkoutPage;

public class StandAloneClass extends BaseTest {

   // String productName = "ZARA COAT 3";


    @Test (dataProvider ="getData",groups={"Purchase"})
    public void submitOrder(HashMap<String,String> Input) throws IOException, InterruptedException {


       // Loginpage landingPage = launchApplication();

        ProductCatalogue productCatalogue = landingPage.loginApplication(Input.get("email"), Input.get("password"));

        List<WebElement> products = productCatalogue.getProductList();  
        productCatalogue.addProdctToCard(Input.get("product"));

        CardPage cartpage = productCatalogue.goToCardPage();

        Boolean match = cartpage.verifyingProductDisplay(Input.get("product"));

        Assert.assertTrue(match);
        checkoutPage checkoutPage = cartpage.goToCheckOut();

        checkoutPage.selectCountry("India");

        ConfirmationPage confirmationPage = checkoutPage.submitOrder();

        String confirmMessage = confirmationPage.getConfirmationMessage();

        Assert.assertTrue(
            confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER.")
        );
    }

    @Test(dependsOnMethods = {"submitOrder"})
    public void OrderHistoryTest(){
        String productName = "ZARA COAT 3";
        ProductCatalogue productCatalogue = landingPage.loginApplication("agaikwad@gmail.com", "Adarsh@1");
        OrderPage orderpage = productCatalogue.goToOrdersPage();
       Assert.assertTrue(orderpage.verifyingOrderDisplay(productName));

    }

    @DataProvider
    public Object[][] getData() throws IOException{
        List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\ecommerceproject\\data\\PurchaseOrder.json");
        return new Object[][] {{data.get(0)},{data.get(1)}};
   }
}   