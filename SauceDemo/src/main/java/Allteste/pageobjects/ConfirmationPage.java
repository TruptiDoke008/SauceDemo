package Allteste.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ConfirmationPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By confirmationHeader = By.xpath("//h2[@class='complete-header']");

    public ConfirmationPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public String getConfirmationMessage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationHeader));
        WebElement message = driver.findElement(confirmationHeader);
        return message.getText();
    }
}
