package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.LoginPage;
import utilities.DriverFactory;
import utilities.ExcelUtils;
import utilities.Log;

public class LoginTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        Log.info("Launching Browser");

        driver = DriverFactory.getDriver();

        driver.get("https://opensource-demo.orangehrmlive.com/");

        DriverFactory.getWait().until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("username")));

        Log.info("OrangeHRM Login Page Loaded");
    }

    @DataProvider(name = "excelData")
    public Object[][] excelData() throws Exception {

        return ExcelUtils.getExcelData();
    }

    @Test(dataProvider = "excelData")
    public void loginTest(String username,
                          String password) {

        Log.info("Starting Login Test");

        LoginPage page = new LoginPage(driver);

        page.login(username, password);

        Log.info("Login Test Completed");
    }

    @AfterMethod
    public void closeBrowser() {

        Log.info("Closing Browser");

        DriverFactory.quitDriver();
    }
}
