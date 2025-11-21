package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By sortDropdown = By.cssSelector("select.product_sort_container");
    private By products = By.cssSelector(".inventory_item");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

  
    public void sortBy(String text) {
        Select select = new Select(driver.findElement(sortDropdown));
        select.selectByVisibleText(text);
    }

   
    public List<WebElement> getAllProducts() {
        return driver.findElements(products);
    }

    public String getProductName(WebElement item) {
        return item.findElement(By.className("inventory_item_name")).getText();
    }


    public double getProductPrice(WebElement item) {
        String price = item.findElement(By.className("inventory_item_price")).getText()
                .replace("$", "")
                .trim();
        return Double.parseDouble(price);
    }

    public void addToCartByName(String name) {
        String xp = "//div[@class='inventory_item_name' and text()='" + name + 
                "']/ancestor::div[@class='inventory_item']//button";

        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(xp))
        );

        btn.click();
    }
}
