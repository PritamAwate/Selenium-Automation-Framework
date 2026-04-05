package pritamawateacademy.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pritamawateacademy.TestComponents.BaseTest;
import pritamawateacademy.pageobjects.*;

public class SubmitOrderTest extends BaseTest
{

    @Test(dataProvider  = "getData", groups = "Purchase")
    public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException
    {
        // TODO Auto-generated method stub
        ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));

        //this line is unused and can be deleted
        //testing webhook by adding this line
        List<WebElement> products = productCatalogue.getProductList();

        productCatalogue.addProductToCart(input.get("product"));
        CartPage cartPage = productCatalogue.goToCartPage();

        Boolean match = cartPage.VerifyProductDisplay(input.get("product"));
        Assert.assertTrue(match);
        CheckoutPage checkoutPage = cartPage.GoToCheckout();
        checkoutPage.SelectCountry("India");
        ConfirmationPage confirmationPage = checkoutPage.submitOrder();

        String confirmMessage = confirmationPage.getConfirmationMessage();
        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

    }

    @Test(dependsOnMethods = {"submitOrder()"})
    public void OrderHistoryTest()
    {
        String productName = "ZARA COAT 3";
        ProductCatalogue productCatalogue = landingPage.loginApplication("pritam.awate1412@gmail.com", "Pritam@99");
        OrderPage orderPage = productCatalogue.goToOrdersPage();
        Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
    }


    @DataProvider
    public Object[][] getData() throws IOException
    {
        List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")
                + "/src/test/java/pritamawateacademy/data/PurchaseOrder.json");
        return new Object[][]  {{data.get(0)},{data.get(1)}};
    }

}
