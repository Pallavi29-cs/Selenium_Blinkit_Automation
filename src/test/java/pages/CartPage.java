package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

 
    By viewCart = By.xpath("//div[contains(@class,'CartButton__Button')]");

    By minusButton = By.xpath("(//div[contains(@class,'AddToCart__AddMinusIcon')])[1]");

    By cartItems = By.xpath("//div[contains(@class,'DefaultProductCard__Container')]");
    
    By totalAmount = By.xpath("//div[contains(@class,'CheckoutStrip__NetPriceText')]");
    
    By firstProductPrice = By.xpath("(//div[contains(@class,'DefaultProductCard__Price-sc')])[1]");
    
    
    
    public void openCart() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(viewCart));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", driver.findElement(viewCart));

        System.out.println("Cart Opened Successfully");
    }
    
    public int getCartItemCount() {

        return driver.findElements(cartItems).size();

    }
    
    public int getCartTotal() {

        String total = driver.findElement(totalAmount).getText();

        total = total.replace("₹", "").replace(",", "").trim();

        return Integer.parseInt(total);
    }
    public int getFirstProductPrice() {

        String price = driver.findElement(firstProductPrice).getText();

        price = price.replace("₹", "").replace(",", "").trim();

        return Integer.parseInt(price);   
    }
    public void removeProduct() {

        wait.until(ExpectedConditions.elementToBeClickable(minusButton)).click();

        System.out.println("One Product Removed Successfully");
    }
}