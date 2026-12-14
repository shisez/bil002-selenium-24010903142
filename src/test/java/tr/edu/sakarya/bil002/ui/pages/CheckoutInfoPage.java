package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Ödeme adım 1: teslimat bilgileri formu (checkout-step-one.html).
 */
public class CheckoutInfoPage extends BasePage {

    private static final By AD = By.id("first-name");
    private static final By SOYAD = By.id("last-name");
    private static final By POSTA_KODU = By.id("postal-code");
    private static final By DEVAM_BUTONU = By.id("continue");
    private static final By HATA_MESAJI = By.cssSelector("[data-test='error']");

    public CheckoutInfoPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutInfoPage yuklenmesiniBekle() {
        basligiBekle("Checkout: Your Information");
        return this;
    }

    public void bilgileriGirVeDevamEt(String ad, String soyad, String postaKodu) {
        yaz(AD, ad);
        yaz(SOYAD, soyad);
        yaz(POSTA_KODU, postaKodu);
        tikla(DEVAM_BUTONU);
    }

    public String hataMesaji() {
        return metin(HATA_MESAJI);
    }
}
