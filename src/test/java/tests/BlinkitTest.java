package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.HomePage;
import pages.LocationPage;
import pages.SearchPage;
import pages.FooterPage;


public class BlinkitTest extends BaseTest {

    @Test
    public void blinkitAutomation() throws Exception {

        HomePage home = new HomePage(driver);
        LocationPage location = new LocationPage(driver);
        SearchPage search = new SearchPage(driver);
        CartPage cart = new CartPage(driver);
        FooterPage footer = new FooterPage(driver);
        

        // Select Delivery Location
        location.selectLocation("Whitefield");

        Thread.sleep(2000);

        // Add First Product
        home.searchProduct("Milk");
        search.addProduct();

        Thread.sleep(2000);

        // Add Second Product
        search.searchProduct("Bread");
        search.addProduct();

        Thread.sleep(2000);

         //Add Third Product
        search.searchProduct("Egg");
        search.addProduct();

        Thread.sleep(3000);

        System.out.println("All products added successfully.");

        // Open Cart
        cart.openCart();

        Thread.sleep(3000);

        // ===========================
        // Requirement 1
        // Verify Product Count
        // ===========================

        int actualCount = cart.getCartItemCount();

        System.out.println("Items in Cart = " + actualCount);

        Assert.assertEquals(actualCount, 3,
                "Cart should contain exactly 3 products.");

        System.out.println("✅ Verified 3 products are present in the cart.");

        // ===========================
        // Requirement 2
        // Verify Cart Total
        // ===========================

        int total = cart.getCartTotal();

        System.out.println("Cart Total = ₹" + total);

        Assert.assertTrue(total > 0,
                "Cart total should be greater than zero.");

        System.out.println("✅ Cart total verified successfully.");

        // ===========================
        // Requirement 4
        // Store Total Before Remove
        // ===========================

        int totalBefore = cart.getCartTotal();

        // Store First Product Price
        int removedProductPrice = cart.getFirstProductPrice();

        System.out.println("Total Before Remove = ₹" + totalBefore);
        System.out.println("Removed Product Price = ₹" + removedProductPrice);

        // ===========================
        // Requirement 3
        // Remove Product
        // ===========================

        int beforeRemove = cart.getCartItemCount();

        System.out.println("Items Before Remove = " + beforeRemove);

        cart.removeProduct();

        Thread.sleep(3000);

        int afterRemove = cart.getCartItemCount();

        System.out.println("Items After Remove = " + afterRemove);

        Assert.assertEquals(afterRemove, beforeRemove - 1);

        System.out.println("✅ One product removed successfully.");

        // ===========================
        // Requirement 4
        // Verify Updated Total
        // ===========================

        int totalAfter = cart.getCartTotal();

        System.out.println("Total After Remove = ₹" + totalAfter);

        Assert.assertEquals(totalAfter,
                totalBefore - removedProductPrice,
                "Updated cart total is incorrect.");

        System.out.println("✅ Updated total verified successfully.");
        
        driver.get("https://blinkit.com/");
        Thread.sleep(3000);
     // Scroll down and open Health & Pharma page
        footer.openHealthPharma();

        Thread.sleep(3000);

        // Verify page opened
        Assert.assertTrue(driver.getTitle().length() > 0);

        System.out.println("✅ Health & Pharma page verified successfully.");

        Thread.sleep(3000);
    }
}