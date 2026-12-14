package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Sipariş tamamlandı sayfası (checkout-complete.html).
 */
public class CheckoutCompletePage extends BasePage {

    private static final By TESEKKUR_MESAJI = By.className("complete-header");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    public CheckoutCompletePage yuklenmesiniBekle() {
        basligiBekle("Checkout: Complete!");
        return this;
    }

    public String tesekkurMesaji() {
        return metin(TESEKKUR_MESAJI);
    }
}
