package com.praktikum.otomation.testing.demo;

import com.aventstack.extentreports.Status;
import com.praktikum.otomation.demo.CartPage;
import com.praktikum.otomation.demo.HomePage;
import com.praktikum.otomation.demo.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class untuk feature Shopping Cart
 */
public class ShoppingCartTest extends BaseTest {

    @Test(priority = 1, description = "Test menambahkan single product ke cart")
    public void testAddSingleProductToCart() {
        test.log(Status.INFO, "Mulai test tambah 1 produk");

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.goToHomePage();
        homePage.addToCart(0);

        String cartQty = homePage.getCartItemCount();
        Assert.assertNotEquals(cartQty, "0", "Cart quantity harus bertambah");

        homePage.goToCart();

        int itemCount = cartPage.getItemCount();
        Assert.assertTrue(itemCount > 0, "Cart harus berisi item");

        cartPage.removeItem(0);
        test.log(Status.PASS, "Test add single product berhasil");
    }

    @Test(priority = 2, description = "Test menambahkan multiple product ke cart")
    public void testAddMultipleProductsToCart() {
        test.log(Status.INFO, "Mulai test tambah multiple produk");

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.goToHomePage();
        homePage.addToCart(0);
        homePage.addToCart(1);

        homePage.goToCart();

        int itemCount = cartPage.getItemCount();
        Assert.assertTrue(itemCount >= 2, "Minimal 2 item di cart");

        while (!cartPage.isEmpty()) {
            cartPage.removeItem(0);
        }

        test.log(Status.PASS, "Test add multiple product berhasil");
    }

    @Test(priority = 3, description = "Test update quantity di cart")
    public void testUpdateProductQuantity() {
        test.log(Status.INFO, "Mulai test update quantity");

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.goToHomePage();
        homePage.addToCart(0);
        homePage.goToCart();

        cartPage.updateQuantity(0, 3);

        String total = cartPage.getTotal();
        Assert.assertNotNull(total, "Total harus terupdate");

        cartPage.removeItem(0);
        test.log(Status.PASS, "Test update quantity berhasil");
    }

    @Test(priority = 4, description = "Test remove product dari cart")
    public void testRemoveProductFromCart() {
        test.log(Status.INFO, "Mulai test remove product");

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.goToHomePage();
        homePage.addToCart(0);
        homePage.goToCart();

        cartPage.removeItem(0);

        Assert.assertTrue(cartPage.isEmpty(), "Cart harus kosong");
        test.log(Status.PASS, "Test remove product berhasil");
    }

    @Test(priority = 5, description = "Test continue shopping")
    public void testContinueShopping() {
        test.log(Status.INFO, "Mulai test continue shopping");

        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.goToHomePage();
        homePage.addToCart(0);
        homePage.goToCart();

        cartPage.continueShopping();

        Assert.assertTrue(driver.getCurrentUrl().contains("home"),
                "Harus kembali ke home page");

        homePage.goToCart();
        cartPage.removeItem(0);
        test.log(Status.PASS, "Test continue shopping berhasil");
    }

    @Test(priority = 6, description = "Test empty cart")
    public void testEmptyCart() {
        test.log(Status.INFO, "Mulai test empty cart");

        CartPage cartPage = new CartPage(driver);
        cartPage.goToCartPage();

        Assert.assertTrue(cartPage.isEmpty(), "Cart baru harus kosong");
        test.log(Status.PASS, "Test empty cart berhasil");
    }
}
