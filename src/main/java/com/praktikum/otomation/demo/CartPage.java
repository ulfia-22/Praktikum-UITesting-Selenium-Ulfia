package com.praktikum.otomation.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

/**
 * Page Object untuk halaman Shopping Cart
 */
public class CartPage extends BasePage {

    @FindBy(className = "cart-item-row")
    private List<WebElement> getCartItemstems;

    @FindBy(name = "removefromcart")
    private List<WebElement> removeCheckboxes;

    @FindBy(name = "updatecart")
    private WebElement updateCartButton;

    @FindBy(className = "cart-total")
    private WebElement cartTotal;

    @FindBy(name = "itemquantity")
    private List<WebElement> quantityInputs;

    @FindBy(id = "termsofservice")
    private WebElement termsCheckbox;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(className = "order-summary-content")
    private WebElement emptyCartMessage;

    // Constructor
    public CartPage(WebDriver driver) {
        super(driver);
    }

    // ✅ Update Quantity (FIXED)
    public void updateQuantity(int itemIndex, int quantity) {
        if (itemIndex >= 0 && itemIndex < quantityInputs.size()) {
            WebElement qtyInput = quantityInputs.get(itemIndex);
            qtyInput.clear();
            qtyInput.sendKeys(String.valueOf(quantity));

            updateCartButton.click();

            // gunakan wait dari BasePage
            wait.until(ExpectedConditions.visibilityOf(cartTotal));
        }
    }

    // ✅ Get Total (FIXED)
    public String getTotal() {
        wait.until(ExpectedConditions.visibilityOf(cartTotal));
        return cartTotal.getText();
    }

    // ✅ Checkout (FIXED)
    public void checkout() {
        if (!termsCheckbox.isSelected()) {
            termsCheckbox.click();
        }
        checkoutButton.click();
    }

    public void removeItem(int i) {
        List<WebElement> removeButtons =
                driver.findElements(By.cssSelector(".remove, .btn-remove, .cart-remove"));

        if (!removeButtons.isEmpty()) {
            removeButtons.get(0).click();
        }
    }
    // ===== ELEMENT =====

    // List item di cart
    @FindBy(className = "cart-item-row")
    private List<WebElement> cartItems;

    // Tombol cart (icon / menu)
    @FindBy(id = "cartur")
    private WebElement cartButton;

    // Tombol Continue Shopping
    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    // ===== METHOD =====

    /**
     * Mengambil jumlah item di cart
     */
    public int getItemCount() {
        return cartItems.size();
    }

    /**
     * Mengecek apakah cart kosong
     */
    public boolean isEmpty() {
        return cartItems.isEmpty();
    }

    /**
     * Navigasi ke halaman cart
     */
    public void goToCartPage() {
        wait.until(ExpectedConditions.elementToBeClickable(cartButton));
        cartButton.click();
    }

    /**
     * Kembali ke halaman shopping
     */
    public void continueShopping() {
        wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton));
        continueShoppingButton.click();
    }
}





