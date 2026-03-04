package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    By searchBox = By.id("search_product");
    By searchBtn = By.id("submit_search");
    By productList = By.xpath("//div[@class='features_items']//div[@class='product-image-wrapper']");
    //add to cart 
    By firstAddToCartBtn = By.xpath("(//a[contains(text(),'Add to cart')])[1]");
    By viewCartBtn = By.xpath("//u[text()='View Cart']");
 

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchProduct(String productName) {
        driver.findElement(searchBox).sendKeys(productName);
        driver.findElement(searchBtn).click();
    }

    public boolean isProductListDisplayed() {
        return driver.findElements(productList).size() > 0;
    }
    //add to cart 
    
    public void addFirstProductToCart() {
        driver.findElement(firstAddToCartBtn).click();
    }
    
    public void clickViewCart() {
        driver.findElement(viewCartBtn).click();
    }
}
