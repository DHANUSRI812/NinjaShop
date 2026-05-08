package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    By checkout =
            By.linkText("Checkout");

    By confirmOrder =
            By.id("button-confirm");

    By successMessage =
            By.xpath("//h1[contains(text(),'Your order has been placed')]");

    public void completeCheckout() {

        driver.get(
                "https://tutorialsninja.com/demo/index.php?route=checkout/checkout"
        );
    }

    public boolean isOrderPlaced() {

        return driver.findElements(successMessage).size() > 0;
    }
}