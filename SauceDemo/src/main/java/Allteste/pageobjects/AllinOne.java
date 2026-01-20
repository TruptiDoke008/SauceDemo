package Allteste.pageobjects;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AllinOne {

    public static void main(String[] args) {

    	ChromeOptions options = new ChromeOptions();

    	// Disable Chrome security + password alerts
    	options.addArguments("--disable-notifications");
    	options.addArguments("--disable-infobars");
    	options.addArguments("--disable-save-password-bubble");
    	options.addArguments("--disable-features=PasswordLeakDetection");
    	options.addArguments("--disable-features=PasswordManagerOnboarding");
    	options.addArguments("--disable-features=AutofillServerCommunication");
    	options.addArguments("--disable-features=SafetyCheck");

    	Map<String, Object> prefs = new HashMap<>();
    	prefs.put("credentials_enable_service", false);
    	prefs.put("profile.password_manager_enabled", false);
    	prefs.put("profile.password_manager_leak_detection", false);
    	prefs.put("safebrowsing.enabled", false);

    	options.setExperimentalOption("prefs", prefs);

    	WebDriver driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.saucedemo.com/");

        // Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until inventory page loads
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_list")));

        String productName = "Sauce Labs Bike Light";

        // 🔥 Locate Add to Cart button using product name → parent → button
        WebElement addToCartButton = driver.findElement(By.xpath(
                "//div[@class='inventory_item' and .//div[text()='" + productName + "']]//button"
        ));

        // Wait and click
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();

        System.out.println("Item added to cart");

        // click on cart button
        driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("cart_item")));
        
        WebElement cartProduct = driver.findElement(
                By.xpath("//div[@class='inventory_item_name' and text()='" + productName + "']")
        );

        // Normal Java assert
        assert cartProduct.isDisplayed() 
                : "Product is NOT available in the cart";

        System.out.println("Product is available in the cart");
        
        //checkout
        driver.findElement(By.id("checkout")).click();
        
        //Checkout info
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='checkout_info']")));
        
        driver.findElement(By.id("first-name")).sendKeys("Trupti");
        driver.findElement(By.id("last-name")).sendKeys("Doke");
        driver.findElement(By.id("postal-code")).sendKeys("400709");
        
        driver.findElement(By.id("continue")).click();
        
        //Continue
        WebElement total = driver.findElement(By.xpath("//div[@data-test='total-label']"));
        String totalPice = total.getText();
        System.out.println(totalPice);
        
        //click on Finish
        driver.findElement(By.id("finish")).click();
        
        //Confirmation page
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout_complete_container")));
        WebElement confirmation = driver.findElement(By.xpath("//h2[@class='complete-header']"));
        String finalMessage = confirmation.getText();
        
        System.out.println(finalMessage);
    }
}
