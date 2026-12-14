package tr.edu.sakarya.bil002.ui.pages;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

/**
 * Ürünler sayfası (inventory.html): ürün listesi, sıralama, sepete ekleme, sepet rozeti ve menü.
 */
public class InventoryPage extends BasePage {

    private static final By URUN_ADLARI = By.className("inventory_item_name");
    private static final By URUN_FIYATLARI = By.className("inventory_item_price");
    private static final By SIRALAMA = By.className("product_sort_container");
    private static final By SEPET_ROZETI = By.className("shopping_cart_badge");
    private static final By SEPET_BAGLANTISI = By.className("shopping_cart_link");
    private static final By MENU_BUTONU = By.id("react-burger-menu-btn");
    private static final By CIKIS_BAGLANTISI = By.id("logout_sidebar_link");
    private static final By MENU_PANELI = By.className("bm-menu-wrap");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    /** Ürün adına göre o ürünün kartındaki buton (Add to cart / Remove). */
    private static By urunButonu(String urunAdi) {
        return By.xpath("//div[contains(@class,'inventory_item_name') and normalize-space()='" + urunAdi + "']"
                + "/ancestor::div[contains(@class,'inventory_item_description')]//button");
    }

    public InventoryPage yuklenmesiniBekle() {
        basligiBekle("Products");
        return this;
    }

    public List<String> urunAdlari() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(URUN_ADLARI)).stream()
                .map(e -> e.getText().trim())
                .collect(Collectors.toList());
    }

    public List<Double> urunFiyatlari() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(URUN_FIYATLARI)).stream()
                .map(e -> tutar(e.getText()))
                .collect(Collectors.toList());
    }

    /** Sıralama seçeneği: az, za, lohi, hilo. */
    public void sirala(String secenek) {
        new Select(tiklanabilir(SIRALAMA)).selectByValue(secenek);
        wait.until(ExpectedConditions.attributeToBe(SIRALAMA, "value", secenek));
    }

    public void sepeteEkle(String urunAdi) {
        tikla(urunButonu(urunAdi));
        wait.until(ExpectedConditions.textToBe(urunButonu(urunAdi), "Remove"));
    }

    /**
     * Sepet rozetindeki sayıyı döndürür. Önce beklenen değere gelmesi beklenir (rozet React ile
     * güncellenir); süre dolarsa gerçek değer okunur ve doğrulamayı adım tanımı yapar.
     */
    public int sepetSayisi(int beklenen) {
        try {
            if (beklenen == 0) {
                wait.until(ExpectedConditions.invisibilityOfElementLocated(SEPET_ROZETI));
            } else {
                wait.until(ExpectedConditions.textToBe(SEPET_ROZETI, String.valueOf(beklenen)));
            }
        } catch (TimeoutException e) {
            // Beklenen değere gelmedi; aşağıda gerçek değer okunur ve assertion başarısız olur.
        }
        List<WebElement> rozet = driver.findElements(SEPET_ROZETI);
        return rozet.isEmpty() ? 0 : Integer.parseInt(rozet.get(0).getText().trim());
    }

    public CartPage sepeteGit() {
        tikla(SEPET_BAGLANTISI);
        return new CartPage(driver).yuklenmesiniBekle();
    }

    public LoginPage cikisYap() {
        tikla(MENU_BUTONU);
        // Yan menü kayarak açılır; açılma tamamlanmadan tıklanırsa tıklama boşa gider.
        wait.until(ExpectedConditions.attributeToBe(MENU_PANELI, "aria-hidden", "false"));
        tikla(CIKIS_BAGLANTISI);
        return new LoginPage(driver);
    }
}
