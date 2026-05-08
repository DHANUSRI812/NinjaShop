package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.ProductPage;

public class CartTest extends BaseTest {

    @Test
    public void addToCartTest() {

        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        productPage.searchProduct("iPhone");
        productPage.openFirstProduct();

        cartPage.addProductToCart();
        cartPage.openCart();

        Assert.assertTrue(driver.getPageSource().contains("iPhone"));
    }
}