package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {

    WebDriver driver;
    WebDriverWait wait;

    public SearchPage(WebDriver driver) {

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Search box on Search Page
    By searchInput = By.xpath("//input[contains(@class,'SearchBarContainer__Input')]");

    // First ADD button
    By addButton = By.xpath("(//div[text()='ADD'])[1]");

    public void searchProduct(String product) {

        wait.until(ExpectedConditions.elementToBeClickable(searchInput));

        driver.findElement(searchInput).click();

        driver.findElement(searchInput).sendKeys(Keys.CONTROL + "a");
        driver.findElement(searchInput).sendKeys(Keys.DELETE);

        driver.findElement(searchInput).sendKeys(product);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Searching : " + product);
    }

    public void addProduct() {

        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();

        System.out.println("Product Added");

    }
}