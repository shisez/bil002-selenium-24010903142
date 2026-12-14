package tr.edu.sakarya.bil002.ui.pages;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Sepet sayfası (cart.html).
 */
public class CartPage extends BasePage {

    private static final By SEPET_URUNLERI = By.className("cart_item");
    private static final By URUN_ADLARI = By.cssSelector(".cart_item .inventory_item_name");
    private static final By ODEME_BUTONU = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    private static By cikarButonu(String urunAdi) {
        return By.xpath("//div[contains(@class,'inventory_item_name') and normalize-space()='" + urunAdi + "']"
                + "/ancestor::div[contains(@class,'cart_item')]//button");
    }

    public CartPage yuklenmesiniBekle() {
        basligiBekle("Your Cart");
        return this;
    }

    public List<String> urunAdlari() {
        gorunur(ODEME_BUTONU);
        return driver.findElements(URUN_ADLARI).stream()
                .map(e -> e.getText().trim())
                .collect(Collectors.toList());
    }

    public void urunCikar(String urunAdi) {
        tikla(cikarButonu(urunAdi));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(cikarButonu(urunAdi)));
    }

    public int urunSayisi() {
        gorunur(ODEME_BUTONU);
        return driver.findElements(SEPET_URUNLERI).size();
    }

    public CheckoutInfoPage odemeyeGec() {
        tikla(ODEME_BUTONU);
        return new CheckoutInfoPage(driver).yuklenmesiniBekle();
    }
}
