package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FooterPage {

    WebDriver driver;
    WebDriverWait wait;

    public FooterPage(WebDriver driver) {

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Health & Pharma Link
    By healthPharma = By.linkText("Health & Pharma");

    public void openHealthPharma() throws Exception {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Scroll to the bottom of the page
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

        Thread.sleep(3000);

        wait.until(ExpectedConditions.elementToBeClickable(healthPharma)).click();

        System.out.println("Health & Pharma page opened successfully.");
    }
}