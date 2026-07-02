package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.HomePage;
import pages.LocationPage;
import pages.SearchPage;

public class BlinkitTest extends BaseTest {

    @Test
    public void blinkitAutomation() throws Exception {

        HomePage home = new HomePage(driver);
        LocationPage location = new LocationPage(driver);
        SearchPage search = new SearchPage(driver);
        CartPage cart = new CartPage(driver);

        // Select Delivery Location
        location.selectLocation("Whitefield");

        Thread.sleep(2000);

        // First Product
        home.searchProduct("Milk");
        search.addProduct();

        Thread.sleep(2000);

        // Second Product
        search.searchProduct("Bread");
        search.addProduct();

        Thread.sleep(2000);

        // Third Product
        search.searchProduct("Egg");
        search.addProduct();

        // 🔥 Debugging pause
        Thread.sleep(10000);

        System.out.println("All products added successfully.");

     // Open Cart
        cart.openCart();
     // Open Cart
        cart.openCart();

        Thread.sleep(2000);

        // Remove One Product
        cart.removeProduct();

        Thread.sleep(3000);
    }
}