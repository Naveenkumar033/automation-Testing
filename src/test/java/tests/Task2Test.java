package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;

public class Task2Test extends BaseTest {

    @Test
    public void test_ListA_ListB_Case_C() {

        LoginPage login = new LoginPage(driver);
        login.login("standard_user", "secret_sauce");

        ProductsPage pp = new ProductsPage(driver);
        pp.sortBy("Name (A to Z)");

        List<WebElement> all = pp.getAllProducts();

        List<WebElement> listA = all.subList(0, 3);
        List<WebElement> listB = all.subList(3, 6);

       
        WebElement lowestA = listA.get(0);
        double lowPrice = pp.getProductPrice(lowestA);

        for (WebElement p : listA) {
            double pr = pp.getProductPrice(p);
            if (pr < lowPrice) {
                lowPrice = pr;
                lowestA = p;
            }
        }

        String lowestName = pp.getProductName(lowestA);

        WebElement highestB = listB.get(0);
        double highPrice = pp.getProductPrice(highestB);

        for (WebElement p : listB) {
            double pr = pp.getProductPrice(p);
            if (pr > highPrice) {
                highPrice = pr;
                highestB = p;
            }
        }

        String highestName = pp.getProductName(highestB);

        pp.addToCartByName(lowestName);
        pp.addToCartByName(highestName);

        driver.findElement(By.cssSelector(".shopping_cart_link")).click();

        List<WebElement> cartItems = driver.findElements(By.cssSelector(".cart_item"));

        Assert.assertEquals(cartItems.size(), 2);

        boolean aFound = false;
        boolean bFound = false;

        for (WebElement item : cartItems) {
            String name = item.findElement(By.className("inventory_item_name")).getText();

            if (name.equals(lowestName)) {
                aFound = true;
            }
            if (name.equals(highestName)) {
                bFound = true;
            }
        }

        Assert.assertTrue(aFound);
        Assert.assertTrue(bFound);
    }
}
