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

    // Green Cart Button
    By viewCart = By.xpath("//div[contains(@class,'CartButton__Button')]");

    // Minus Button
    By minusButton = By.xpath("(//div[contains(@class,'AddToCart__AddMinusIcon')])[1]");

    public void openCart() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(viewCart));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", driver.findElement(viewCart));

        System.out.println("Cart Opened Successfully");
    }

    public void removeProduct() {

        wait.until(ExpectedConditions.elementToBeClickable(minusButton)).click();

        System.out.println("One Product Removed Successfully");
    }
}