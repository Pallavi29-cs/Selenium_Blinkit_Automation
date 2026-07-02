package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

@SuppressWarnings("unused")
public class LocationPage {

    WebDriver driver;
    WebDriverWait wait;

    public LocationPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By locationBox = By.name("select-locality");

    By firstLocation = By.xpath("//div[contains(@class,'LocationSearchList__LocationListContainer')]");

    public void selectLocation(String location) throws Exception {

        wait.until(ExpectedConditions.visibilityOfElementLocated(locationBox));

        driver.findElement(locationBox).sendKeys(location);

        Thread.sleep(2000);

        wait.until(ExpectedConditions.elementToBeClickable(firstLocation)).click();

        System.out.println("Location Selected");

    }

}