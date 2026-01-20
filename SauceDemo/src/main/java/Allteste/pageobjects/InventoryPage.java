package Allteste.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InventoryPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By inventoryList = By.className("inventory_list");
	
	    public InventoryPage(WebDriver driver, WebDriverWait wait) {
	        this.driver = driver;
	        this.wait = wait;
	    }

    public void waitForPageLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(inventoryList));
    }

    // Generic add product to cart method
    public void addProductToCart(String productName) {
        WebElement addToCartButton = driver.findElement(By.xpath(
            "//div[@class='inventory_item' and .//div[text()='" + productName + "']]//button"
        ));
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }

    public void goToCart() {
        driver.findElement(By.className("shopping_cart_link")).click();
    }
}
