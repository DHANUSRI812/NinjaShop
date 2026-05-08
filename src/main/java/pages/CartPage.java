package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    // Constructor
    public CartPage(WebDriver driver) {

        super(driver);
    }

    /*
     ==========================================
                    LOCATORS
     ==========================================
    */

    By addToCartButton =
            By.id("button-cart");

    By cartButton =
            By.id("cart-total");

    By viewCartLink =
            By.xpath("//strong[text()=' View Cart']");

    By removeButton =
            By.cssSelector(".btn-danger");

    /*
     ==========================================
                 ADD PRODUCT TO CART
     ==========================================
    */

    public void addProductToCart() {

        click(addToCartButton);
    }

    /*
     ==========================================
                     OPEN CART
     ==========================================
    */

    public void openCart() {

        click(cartButton);

        click(viewCartLink);
    }

    /*
     ==========================================
                  REMOVE PRODUCT
     ==========================================
    */

    public void removeProduct() {

        click(removeButton);
    }

    /*
     ==========================================
                 CART EMPTY VALIDATION
     ==========================================
    */

    public boolean isCartEmpty() {

        return driver.getPageSource()
                .contains("Your shopping cart is empty");
    }

    /*
     ==========================================
                PRODUCT ADDED VALIDATION
     ==========================================
    */

    public boolean isProductAdded() {

        return driver.getPageSource()
                .contains("iPhone");
    }
}