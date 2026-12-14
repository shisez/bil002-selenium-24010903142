package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.pages.InventoryPage;
import tr.edu.sakarya.bil002.ui.pages.LoginPage;
import tr.edu.sakarya.bil002.ui.support.DriverFactory;

/**
 * giris.feature adımları + diğer feature'ların ortak "giriş yapılmış" ön koşulu.
 */
public class GirisAdimlari {

    private LoginPage girisSayfasi() {
        return new LoginPage(DriverFactory.driver());
    }

    @Given("giriş sayfası açılır")
    public void girisSayfasiAcilir() {
        girisSayfasi().ac();
    }

    @Given("standart kullanıcı ile giriş yapılmıştır")
    public void standartKullaniciIleGirisYapilmistir() {
        girisSayfasi().ac().girisYap("standard_user", "secret_sauce");
        new InventoryPage(DriverFactory.driver()).yuklenmesiniBekle();
    }

    @When("{string} kullanıcı adı ve {string} şifresiyle giriş yapılır")
    public void girisYapilir(String kullaniciAdi, String sifre) {
        girisSayfasi().girisYap(kullaniciAdi, sifre);
    }

    @When("menüden çıkış yapılır")
    public void menudenCikisYapilir() {
        new InventoryPage(DriverFactory.driver()).cikisYap();
    }

    @Then("ürünler sayfası görüntülenmeli")
    public void urunlerSayfasiGoruntulenmeli() {
        InventoryPage sayfa = new InventoryPage(DriverFactory.driver()).yuklenmesiniBekle();
        assertEquals("Products", sayfa.baslik());
    }

    @Then("sayfa adresi {string} içermeli")
    public void sayfaAdresiIcermeli(String parca) {
        String adres = DriverFactory.driver().getCurrentUrl();
        assertTrue(adres.contains(parca), "Beklenen adres parçası: " + parca + ", gerçek adres: " + adres);
    }

    @Then("{string} hata mesajı görüntülenmeli")
    public void hataMesajiGoruntulenmeli(String beklenen) {
        assertEquals(beklenen, girisSayfasi().hataMesaji());
    }

    @Then("kullanıcı giriş sayfasında olmalı")
    public void kullaniciGirisSayfasindaOlmali() {
        LoginPage sayfa = girisSayfasi();
        assertTrue(sayfa.girisFormuGorunuyor(), "Giriş formu görünmüyor");
        assertEquals(LoginPage.ADRES, DriverFactory.driver().getCurrentUrl());
    }
}
