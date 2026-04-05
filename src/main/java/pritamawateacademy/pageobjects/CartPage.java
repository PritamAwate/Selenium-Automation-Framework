package pritamawateacademy.pageobjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pritamawateacademy.AbstractComponents.AbstractComponent;

import java.time.Duration;
import java.util.List;

public class CartPage extends AbstractComponent
{

    WebDriver driver;

    @FindBy(css = ".cartSection h3")
    private List<WebElement> cartProducts;

    @FindBy(css = ".totalRow button")
    WebElement checkoutEle;

    public CartPage(WebDriver driver)
    {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public Boolean VerifyProductDisplay(String productName)
    {
        Boolean match = cartProducts.stream()
                .anyMatch(cartProduct ->
                        cartProduct.getText().equalsIgnoreCase(productName));
        return match;
    }

    public CheckoutPage GoToCheckout()
    {
        // Ensure the element is visible and clickable before interacting
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkoutEle);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(checkoutEle));

        checkoutEle.click();
        return new CheckoutPage(driver);
    }
}
