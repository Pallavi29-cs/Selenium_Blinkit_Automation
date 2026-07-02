package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // First Search Bar (Home Page)
    By firstSearchBar = By.xpath("//div[contains(@class,'SearchBar__AnimationWrapper')]");

    // Second Search Input
    By secondSearchBar = By.xpath("//input[contains(@class,'SearchBarContainer__Input')]");

    public void searchProduct(String productName) {

        // Click first search bar
        wait.until(ExpectedConditions.elementToBeClickable(firstSearchBar)).click();

        // Wait for second search input
        wait.until(ExpectedConditions.visibilityOfElementLocated(secondSearchBar));

        // Type product
        driver.findElement(secondSearchBar).click();
        driver.findElement(secondSearchBar).sendKeys(productName);
        driver.findElement(secondSearchBar).sendKeys(Keys.ENTER);

        System.out.println("Searching : " + productName);
    }
}