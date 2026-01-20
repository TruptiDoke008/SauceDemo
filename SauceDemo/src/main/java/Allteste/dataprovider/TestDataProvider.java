package Allteste.dataprovider;

import org.testng.annotations.DataProvider;

public class TestDataProvider {

    @DataProvider(name = "loginAndProductData")
    public Object[][] getTestData() {
        return new Object[][]{
            {"standard_user", "secret_sauce", "Sauce Labs Bike Light"},
            {"standard_user", "secret_sauce", "Sauce Labs Backpack"}
        };
    }
}
