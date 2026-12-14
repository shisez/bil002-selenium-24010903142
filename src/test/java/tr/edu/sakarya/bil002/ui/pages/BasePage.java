package tr.edu.sakarya.bil002.ui.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Tüm sayfaların ortak yardımcıları. Her etkileşim açık bekleme (WebDriverWait + ExpectedConditions)
 * ile yapılır; Thread.sleep kullanılmaz.
 */
public abstract class BasePage {

    protected static final Duration BEKLEME = Duration.ofSeconds(10);
    protected static final By SAYFA_BASLIGI = By.className("title");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, BEKLEME);
    }

    protected WebElement gorunur(By konum) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(konum));
    }

    protected WebElement tiklanabilir(By konum) {
        return wait.until(ExpectedConditions.elementToBeClickable(konum));
    }

    protected void tikla(By konum) {
        tiklanabilir(konum).click();
    }

    protected void yaz(By konum, String metin) {
        WebElement alan = gorunur(konum);
        alan.clear();
        alan.sendKeys(metin);
    }

    protected String metin(By konum) {
        return gorunur(konum).getText().trim();
    }

    /** Sayfa başlığı (ör. "Products", "Your Cart") belirtilen metne gelene kadar bekler. */
    protected void basligiBekle(String beklenen) {
        wait.until(ExpectedConditions.textToBe(SAYFA_BASLIGI, beklenen));
    }

    public String baslik() {
        return metin(SAYFA_BASLIGI);
    }

    public String adres() {
        return driver.getCurrentUrl();
    }

    /** "$29.99" veya "Item total: $29.99" biçimindeki metinden tutarı çıkarır. */
    protected static double tutar(String metin) {
        return Double.parseDouble(metin.substring(metin.indexOf('$') + 1).trim());
    }
}
