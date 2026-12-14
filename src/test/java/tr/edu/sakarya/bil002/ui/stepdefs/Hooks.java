package tr.edu.sakarya.bil002.ui.stepdefs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import tr.edu.sakarya.bil002.ui.support.DriverFactory;

/**
 * Her senaryodan önce tarayıcıyı açar, sonra kapatır. Başarısız senaryoda ekran görüntüsü alınır:
 * target/screenshots/ altına kaydedilir ve Cucumber HTML raporuna eklenir.
 */
public class Hooks {

    @Before
    public void tarayiciyiAc() {
        DriverFactory.baslat();
    }

    @After
    public void tarayiciyiKapat(Scenario senaryo) throws IOException {
        try {
            if (senaryo.isFailed()) {
                byte[] goruntu = ((TakesScreenshot) DriverFactory.driver()).getScreenshotAs(OutputType.BYTES);
                senaryo.attach(goruntu, "image/png", senaryo.getName());
                Path klasor = Paths.get("target", "screenshots");
                Files.createDirectories(klasor);
                String dosya = senaryo.getName().replaceAll("[^A-Za-z0-9ğüşöçıİĞÜŞÖÇ_-]+", "_") + ".png";
                Files.write(klasor.resolve(dosya), goruntu);
            }
        } finally {
            DriverFactory.kapat();
        }
    }
}
