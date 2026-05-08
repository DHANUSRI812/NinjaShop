package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductPage;

public class ProductTest extends BaseTest {

    @Test
    public void searchProductTest() {

        ProductPage productPage = new ProductPage(driver);

        productPage.searchProduct("iPhone");

        Assert.assertTrue(driver.getPageSource().contains("iPhone"));
    }
}