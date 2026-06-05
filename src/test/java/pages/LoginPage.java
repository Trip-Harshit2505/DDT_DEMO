package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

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

        Log.info("Entering username");
        usernameTxt.clear();
        usernameTxt.sendKeys(username);

        Log.info("Entering password");
        passwordTxt.clear();
        passwordTxt.sendKeys(password);

        Log.info("Clicking login");
        loginBtn.click();
    }
}
