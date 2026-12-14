package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.pages.CartPage;
import tr.edu.sakarya.bil002.ui.pages.InventoryPage;
import tr.edu.sakarya.bil002.ui.support.DriverFactory;

/**
 * sepet.feature adımları (ödeme senaryoları da sepete ekleme/sepete gitme adımlarını kullanır).
 */
public class SepetAdimlari {

    private InventoryPage urunlerSayfasi() {
        return new InventoryPage(DriverFactory.driver());
    }

    private CartPage sepetSayfasi() {
        return new CartPage(DriverFactory.driver());
    }

    @When("{string} sepete eklenir")
    public void sepeteEklenir(String urunAdi) {
        urunlerSayfasi().sepeteEkle(urunAdi);
    }

    @When("sepete gidilir")
    public void sepeteGidilir() {
        urunlerSayfasi().sepeteGit();
    }

    @When("{string} sepetten çıkarılır")
    public void sepettenCikarilir(String urunAdi) {
        sepetSayfasi().urunCikar(urunAdi);
    }

    @Then("sepet simgesinde {int} ürün görünmeli")
    public void sepetSimgesindeUrunGorunmeli(int adet) {
        assertEquals(adet, urunlerSayfasi().sepetSayisi(adet));
    }

    @Then("sepette {string} bulunmalı")
    public void sepetteBulunmali(String urunAdi) {
        assertTrue(sepetSayfasi().urunAdlari().contains(urunAdi), urunAdi + " sepette bulunamadı");
    }

    @Then("sepette {int} ürün bulunmalı")
    public void sepetteUrunBulunmali(int adet) {
        assertEquals(adet, sepetSayfasi().urunSayisi());
    }
}
