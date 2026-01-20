package Allteste.tests;

import Allteste.pageobjects.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest extends BasePage {

    public WebDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod
    public void setUpTest() {
        setUp();
        driver = super.driver;
        wait = super.wait;
    }

    @AfterMethod
    public void tearDownTest() {
        tearDown();
    }
}
