package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    /*
     ==========================================
              DATA PROVIDER
     ==========================================
    */

    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return new Object[][] {

                {"valid@gmail.com", "valid123", true},
                {"wrong@gmail.com", "wrong123", false}

        };
    }

    /*
     ==========================================
                 LOGIN TEST
     ==========================================
    */

    @Test(dataProvider = "loginData")
    public void verifyLogin(String email,
                            String password,
                            boolean valid) {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.openLoginPage();

        loginPage.login(email, password);

        if(valid) {

            Assert.assertTrue(
                    loginPage.isLoginSuccessful(),
                    "Valid Login Failed"
            );
        }
        else {

            Assert.assertTrue(
                    loginPage.getErrorMessage()
                            .contains("Warning"),
                    "Invalid Login Error Not Displayed"
            );
        }
    }
}