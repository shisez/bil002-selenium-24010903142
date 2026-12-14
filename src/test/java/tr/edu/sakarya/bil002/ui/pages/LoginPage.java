package tr.edu.sakarya.bil002.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Giriş sayfası: https://www.saucedemo.com/
 */
public class LoginPage extends BasePage {

    public static final String ADRES = "https://www.saucedemo.com/";

    private static final By KULLANICI_ADI = By.id("user-name");
    private static final By SIFRE = By.id("password");
    private static final By GIRIS_BUTONU = By.id("login-button");
    private static final By HATA_MESAJI = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage ac() {
        driver.get(ADRES);
        gorunur(GIRIS_BUTONU);
        return this;
    }

    public void girisYap(String kullaniciAdi, String sifre) {
        yaz(KULLANICI_ADI, kullaniciAdi);
        yaz(SIFRE, sifre);
        tikla(GIRIS_BUTONU);
    }

    public String hataMesaji() {
        return metin(HATA_MESAJI);
    }

    public boolean girisFormuGorunuyor() {
        return gorunur(GIRIS_BUTONU).isDisplayed() && gorunur(KULLANICI_ADI).isDisplayed();
    }
}
