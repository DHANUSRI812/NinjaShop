package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    // Constructor
    public ProductPage(WebDriver driver) {

        super(driver);
    }

    /*
     ==========================================
                    LOCATORS
     ==========================================
    */

    By searchBox =
            By.name("search");

    By searchButton =
            By.cssSelector("button.btn-default");

    By firstProduct =
            By.xpath("(//div[@class='product-thumb'])[1]//img");

    /*
     ==========================================
                 SEARCH PRODUCT
     ==========================================
    */

    public void searchProduct(String productName) {

        type(searchBox, productName);

        click(searchButton);
    }

    /*
     ==========================================
               OPEN FIRST PRODUCT
     ==========================================
    */

    public void openFirstProduct() {

        click(firstProduct);
    }

    /*
     ==========================================
             PRODUCT DISPLAY VALIDATION
     ==========================================
    */

    public boolean isProductDisplayed() {

        return driver.getPageSource().contains("iPhone");
    }

    /*
     ==========================================
            NO PRODUCT MESSAGE VALIDATION
     ==========================================
    */

    public boolean isNoProductMessageDisplayed() {

        return driver.getPageSource()
                .contains("There is no product");
    }
}