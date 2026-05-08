package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductPage;
import pages.RegisterPage;

public class NinjaShopTest extends BaseTest {

    @Test(priority = 1)
    public void verifyUserRegistration() {

        RegisterPage registerPage =
                new RegisterPage(driver);

        registerPage.openRegisterPage();

        String email =
                "user" + System.currentTimeMillis()
                        + "@gmail.com";

        registerPage.registerUser(
                "John",
                "David",
                email,
                "9876543210",
                "Password123"
        );

        Assert.assertTrue(
                registerPage.isRegistrationSuccessful(),
                "Registration Failed"
        );
    }

    @Test(priority = 2)
    public void verifyProductSearch() {

        ProductPage productPage =
                new ProductPage(driver);

        productPage.searchProduct("iPhone");

        Assert.assertTrue(
                productPage.isProductDisplayed(),
                "Product Not Displayed"
        );
    }


    @Test(priority = 3)
    public void verifyNoProductMessage() {

        ProductPage productPage =
                new ProductPage(driver);

        productPage.searchProduct("abcdxyz");

        Assert.assertTrue(
                productPage.isNoProductMessageDisplayed(),
                "No Product Message Not Displayed"
        );
    }

    @Test(priority = 4)
    public void verifyAddToCart() {

        ProductPage productPage =
                new ProductPage(driver);

        CartPage cartPage =
                new CartPage(driver);

        productPage.searchProduct("iPhone");

        productPage.openFirstProduct();

        cartPage.addProductToCart();

        Assert.assertTrue(
                cartPage.isProductAdded(),
                "Product Not Added To Cart"
        );
    }


    @Test(priority = 5)
    public void verifyEmptyFieldValidation() {

        RegisterPage registerPage =
                new RegisterPage(driver);

        registerPage.openRegisterPage();

        registerPage.clickContinue();

        Assert.assertTrue(
                registerPage.isWarningDisplayed(),
                "Validation Warning Not Displayed"
        );
    }


}