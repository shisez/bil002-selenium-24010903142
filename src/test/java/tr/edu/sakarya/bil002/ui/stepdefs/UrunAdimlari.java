package tr.edu.sakarya.bil002.ui.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.ui.pages.InventoryPage;
import tr.edu.sakarya.bil002.ui.support.DriverFactory;

/**
 * urunler.feature adımları: listeleme ve sıralama.
 */
public class UrunAdimlari {

    private InventoryPage urunlerSayfasi() {
        return new InventoryPage(DriverFactory.driver());
    }

    @When("ürünler {string} seçeneğine göre sıralanır")
    public void urunlerSiralanir(String secenek) {
        urunlerSayfasi().sirala(secenek);
    }

    @Then("listede {int} ürün görüntülenmeli")
    public void listedeUrunGoruntulenmeli(int adet) {
        assertEquals(adet, urunlerSayfasi().urunAdlari().size());
    }

    @Then("ilk ürün {string} olmalı")
    public void ilkUrunOlmali(String beklenen) {
        assertEquals(beklenen, urunlerSayfasi().urunAdlari().get(0));
    }

    @Then("ürünler {string} düzeninde listelenmeli")
    public void urunlerDuzenindeListelenmeli(String duzen) {
        InventoryPage sayfa = urunlerSayfasi();
        switch (duzen) {
            case "ada göre artan":
                beklenenSirada(sayfa.urunAdlari(), Comparator.naturalOrder());
                break;
            case "ada göre azalan":
                beklenenSirada(sayfa.urunAdlari(), Comparator.reverseOrder());
                break;
            case "fiyata göre artan":
                beklenenSirada(sayfa.urunFiyatlari(), Comparator.naturalOrder());
                break;
            case "fiyata göre azalan":
                beklenenSirada(sayfa.urunFiyatlari(), Comparator.reverseOrder());
                break;
            default:
                throw new IllegalArgumentException("Bilinmeyen sıralama düzeni: " + duzen);
        }
    }

    private static <T> void beklenenSirada(List<T> gercek, Comparator<? super T> karsilastirici) {
        List<T> beklenen = new ArrayList<>(gercek);
        Collections.sort(beklenen, karsilastirici);
        assertEquals(beklenen, gercek, "Liste beklenen düzende değil");
    }
}
