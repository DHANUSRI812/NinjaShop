package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

    WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    By firstName =
            By.id("input-firstname");

    By lastName =
            By.id("input-lastname");

    By email =
            By.id("input-email");

    By telephone =
            By.id("input-telephone");

    By password =
            By.id("input-password");

    By confirmPassword =
            By.id("input-confirm");

    By agree =
            By.name("agree");

    By continueBtn =
            By.xpath("//input[@value='Continue']");

    By successMsg =
            By.xpath("//h1[text()='Your Account Has Been Created!']");

    By warningMsg =
            By.xpath("//div[contains(@class,'alert-danger')]");

    public void openRegisterPage() {

        driver.get(
                "https://tutorialsninja.com/demo/index.php?route=account/register"
        );
    }

    public void registerUser(
            String fName,
            String lName,
            String mail,
            String phone,
            String pass
    ) {

        driver.findElement(firstName).sendKeys(fName);

        driver.findElement(lastName).sendKeys(lName);

        driver.findElement(email).sendKeys(mail);

        driver.findElement(telephone).sendKeys(phone);

        driver.findElement(password).sendKeys(pass);

        driver.findElement(confirmPassword).sendKeys(pass);

        driver.findElement(agree).click();

        driver.findElement(continueBtn).click();
    }

    public boolean isRegistrationSuccessful() {

        return driver.findElements(successMsg).size() > 0;
    }

    public void clickContinue() {

        driver.findElement(continueBtn).click();
    }

    public boolean isWarningDisplayed() {

        return driver.findElements(warningMsg).size() > 0;
    }

    public void enterInvalidEmail() {

        driver.findElement(firstName).sendKeys("John");

        driver.findElement(lastName).sendKeys("David");

        driver.findElement(email).sendKeys("invalidemail");

        driver.findElement(telephone).sendKeys("9876543210");

        driver.findElement(password).sendKeys("Password123");

        driver.findElement(confirmPassword).sendKeys("Password123");

        driver.findElement(agree).click();

        driver.findElement(continueBtn).click();
    }

    public boolean isInvalidEmailDisplayed() {

        return driver.findElements(warningMsg).size() > 0;
    }
}