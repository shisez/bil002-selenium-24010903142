package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.pages.CartPage;
import tr.edu.sakarya.bil002.ui.pages.CheckoutCompletePage;
import tr.edu.sakarya.bil002.ui.pages.CheckoutInfoPage;
import tr.edu.sakarya.bil002.ui.pages.CheckoutOverviewPage;
import tr.edu.sakarya.bil002.ui.support.DriverFactory;

/**
 * odeme.feature adımları: teslimat formu, sipariş özeti, siparişi tamamlama.
 */
public class OdemeAdimlari {

    @When("ödemeye geçilir")
    public void odemeyeGecilir() {
        new CartPage(DriverFactory.driver()).yuklenmesiniBekle().odemeyeGec();
    }

    @When("teslimat bilgileri ad {string}, soyad {string}, posta kodu {string} olarak girilir")
    public void teslimatBilgileriGirilir(String ad, String soyad, String postaKodu) {
        new CheckoutInfoPage(DriverFactory.driver()).bilgileriGirVeDevamEt(ad, soyad, postaKodu);
    }

    @Then("ödeme formunda {string} hatası görüntülenmeli")
    public void odemeFormundaHataGoruntulenmeli(String beklenen) {
        CheckoutInfoPage sayfa = new CheckoutInfoPage(DriverFactory.driver());
        assertEquals(beklenen, sayfa.hataMesaji());
        assertEquals("Checkout: Your Information", sayfa.baslik(), "Hatalı formla bir sonraki adıma geçilmemeli");
    }

    @Then("sipariş özetinde ara toplam {double} dolar olmalı")
    public void siparisOzetindeAraToplamOlmali(double beklenen) {
        double gercek = new CheckoutOverviewPage(DriverFactory.driver()).yuklenmesiniBekle().araToplam();
        assertEquals(beklenen, gercek, 0.001);
    }

    @When("sipariş tamamlanır")
    public void siparisTamamlanir() {
        new CheckoutOverviewPage(DriverFactory.driver()).yuklenmesiniBekle().siparisiTamamla();
    }

    @Then("{string} onay mesajı görüntülenmeli")
    public void onayMesajiGoruntulenmeli(String beklenen) {
        CheckoutCompletePage sayfa = new CheckoutCompletePage(DriverFactory.driver()).yuklenmesiniBekle();
        assertEquals(beklenen, sayfa.tesekkurMesaji());
    }
}
