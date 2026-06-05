package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import utilities.DriverFactory;
import utilities.Log;

public class LoginPage {

    WebDriver driver;

    @FindBy(name = "username")
    WebElement usernameTxt;

    @FindBy(name = "password")
    WebElement passwordTxt;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement loginBtn;

    public LoginPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void login(String username, String password) {

        Log.info("Waiting for Username field");

        DriverFactory.getWait()
                .until(ExpectedConditions.visibilityOf(usernameTxt));

        usernameTxt.clear();
        usernameTxt.sendKeys(username);

        Log.info("Username entered");

        DriverFactory.getWait()
                .until(ExpectedConditions.visibilityOf(passwordTxt));

        passwordTxt.clear();
        passwordTxt.sendKeys(password);

        Log.info("Password entered");

        DriverFactory.getWait()
                .until(ExpectedConditions.elementToBeClickable(loginBtn));

        loginBtn.click();

        Log.info("Login button clicked");
    }
}