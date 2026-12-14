package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Ödeme adım 2: sipariş özeti (checkout-step-two.html).
 */
public class CheckoutOverviewPage extends BasePage {

    private static final By ARA_TOPLAM = By.className("summary_subtotal_label");
    private static final By BITIR_BUTONU = By.id("finish");

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutOverviewPage yuklenmesiniBekle() {
        basligiBekle("Checkout: Overview");
        return this;
    }

    public double araToplam() {
        return tutar(metin(ARA_TOPLAM));
    }

    public CheckoutCompletePage siparisiTamamla() {
        tikla(BITIR_BUTONU);
        return new CheckoutCompletePage(driver).yuklenmesiniBekle();
    }
}
