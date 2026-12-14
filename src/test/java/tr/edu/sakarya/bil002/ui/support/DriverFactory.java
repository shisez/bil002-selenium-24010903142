package tr.edu.sakarya.bil002.ui.support;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Tarayıcıyı (Chrome) başlatır ve senaryolar arasında paylaşılan tek WebDriver örneğini tutar.
 * Sürücü (chromedriver) Selenium Manager tarafından kendiliğinden indirilir.
 * Varsayılan headless'tır; tarayıcıyı görmek için: mvn test -Dheadless=false
 */
public final class DriverFactory {

    private static WebDriver driver;

    private DriverFactory() {
    }

    public static WebDriver baslat() {
        ChromeOptions secenekler = new ChromeOptions();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "true"));
        if (headless) {
            secenekler.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage");
        }
        secenekler.addArguments("--window-size=1366,900", "--disable-notifications", "--disable-search-engine-choice-screen");

        // saucedemo'nun demo şifresi "sızdırılmış parola" uyarısı tetikler; bu pencere tıklamaları engellemesin.
        Map<String, Object> tercihler = new HashMap<>();
        tercihler.put("credentials_enable_service", false);
        tercihler.put("profile.password_manager_enabled", false);
        tercihler.put("profile.password_manager_leak_detection", false);
        secenekler.setExperimentalOption("prefs", tercihler);

        driver = new ChromeDriver(secenekler);
        return driver;
    }

    public static WebDriver driver() {
        if (driver == null) {
            throw new IllegalStateException("WebDriver başlatılmadı (Hooks.@Before çalışmadı mı?)");
        }
        return driver;
    }

    public static void kapat() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
