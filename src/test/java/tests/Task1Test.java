package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;

public class Task1Test extends BaseTest {

    @DataProvider(name = "sortOptions")
    public Object[][] sortOptions() {
        return new Object[][] {
            {"Price (low to high)"},
            {"Price (high to low)"},
            {"Name (A to Z)"}
        };
    }

    @Test(dataProvider = "sortOptions")
    public void testAddFirstItemAfterSort(String sortType) {

        LoginPage login = new LoginPage(driver);
        login.login("standard_user", "secret_sauce");

        ProductsPage pp = new ProductsPage(driver);
        pp.sortBy(sortType);

        WebElement first = pp.getAllProducts().get(0);
        String expectedName = pp.getProductName(first);
        double expectedPrice = pp.getProductPrice(first);

        pp.addToCartByName(expectedName);

        driver.findElement(By.cssSelector(".shopping_cart_link")).click();

        WebElement cartItem = driver.findElement(By.cssSelector(".cart_item"));

        Assert.assertEquals(
                cartItem.findElement(By.className("inventory_item_name")).getText(),
                expectedName
        );

        Assert.assertEquals(
                cartItem.findElement(By.className("inventory_item_price")).getText(),
                "$" + expectedPrice
        );

        Assert.assertEquals(
                cartItem.findElement(By.className("cart_quantity")).getText(),
                "1"
        );
    }
}
