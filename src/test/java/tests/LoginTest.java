package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import pages.LoginPage;
import utilities.*;

public class LoginTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver =
                DriverFactory.getDriver();

        driver.get(
          "https://opensource-demo.orangehrmlive.com/");
    }

    @DataProvider(name="excelData")
    public Object[][] excelData()
            throws Exception {

        return ExcelUtils.getExcelData();
    }

    @Test(dataProvider="excelData")
    public void loginTest(
            String username,
            String password) {

        LoginPage page =
                new LoginPage(driver);

        page.login(username,password);
    }

    @AfterMethod
    public void closeBrowser() {

        driver.quit();
    }
}
