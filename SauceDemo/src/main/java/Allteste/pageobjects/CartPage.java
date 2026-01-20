package Allteste.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By cartItem = By.className("cart_item");
    private By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Check product presence (generic)
    public boolean isProductInCart(String productName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartItem));
        WebElement cartProduct = driver.findElement(
                By.xpath("//div[@class='inventory_item_name' and text()='" + productName + "']")
        );
        return cartProduct.isDisplayed();
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }
}
