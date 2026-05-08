package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    /*
     =====================================================
                    CONSTRUCTOR
     =====================================================
    */

    public HomePage(WebDriver driver) {

        super(driver);
    }

    /*
     =====================================================
                        LOCATORS
     =====================================================
    */

    By searchBox = By.name("search");

    By searchButton =
            By.cssSelector("button.btn.btn-default.btn-lg");

    By myAccount =
            By.xpath("//span[text()='My Account']");

    By loginLink =
            By.linkText("Login");

    By registerLink =
            By.linkText("Register");

    /*
     =====================================================
                    OPEN LOGIN PAGE
     =====================================================
    */

    public void openLoginPage() {

        click(myAccount);

        click(loginLink);
    }

    /*
     =====================================================
                 OPEN REGISTER PAGE
     =====================================================
    */

    public void openRegisterPage() {

        click(myAccount);

        click(registerLink);
    }

    /*
     =====================================================
                    SEARCH PRODUCT
     =====================================================
    */

    public void searchProduct(String productName) {

        type(searchBox, productName);

        click(searchButton);
    }
}