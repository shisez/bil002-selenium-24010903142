# BIL 002 Kısım 2 — Selenium + Cucumber ile Web UI Otomasyonu

[![UI Testleri](https://github.com/shisez/bil002-selenium-24010903142/actions/workflows/ui-tests.yml/badge.svg)](https://github.com/shisez/bil002-selenium-24010903142/actions/workflows/ui-tests.yml)

**Öğrenci:** Taha Tabaver Odabaş — 24010903142
**Kısım 1 reposu:** https://github.com/shisez/bil002-bankaccount-24010903142

## Test edilen uygulama

**https://www.saucedemo.com** (Swag Labs). Swag Labs, Sauce Labs'in UI otomasyonu için yayımladığı herkese açık bir demo mağazasıdır.

**Neden seçildi?**
- Otomasyon için tasarlanmış, kararlı ve herkese açık bir site. CAPTCHA, SMS/2FA veya gerçek ödeme yok.
- Yalnızca sitenin kendi demo hesapları kullanılıyor (`standard_user`, `locked_out_user` / `secret_sauce`).
  Gerçek kişisel veri kullanılmıyor.
- Giriş → ürün listesi → sepet → ödeme akışı tek sitede birden çok sayfayı uçtan uca (E2E) test etmeye
  uygun. Hem pozitif hem negatif senaryo (hatalı giriş, eksik form) üretilebiliyor.

## Test edilen akışlar (4 sayfa / işlev)

| Feature | Sayfa / işlev | Senaryo | Pozitif / Negatif | Scenario Outline |
|---------|---------------|---------|-------------------|------------------|
| `giris.feature` | Giriş sayfası, oturum kapatma | 6 | 2 pozitif, 4 negatif | Evet (4 örnek) |
| `urunler.feature` | Ürün listesi, sıralama (ad/fiyat) | 5 | 5 pozitif | Evet (4 örnek) |
| `sepet.feature` | Sepete ekleme/çıkarma, sepet sayfası | 3 | 3 pozitif | Hayır |
| `odeme.feature` | Teslimat formu, sipariş özeti, sipariş tamamlama | 5 | 2 pozitif, 3 negatif | Evet (3 örnek) |
| **Toplam** | | **19** | 12 pozitif, 7 negatif | 3 Outline |

## Proje yapısı (Page Object Model)

```
src/test/
├── java/tr/edu/sakarya/bil002/ui/
│   ├── pages/        BasePage (ortak bekleme yardımcıları), LoginPage, InventoryPage, CartPage,
│   │                 CheckoutInfoPage, CheckoutOverviewPage, CheckoutCompletePage
│   ├── stepdefs/     GirisAdimlari, UrunAdimlari, SepetAdimlari, OdemeAdimlari, Hooks
│   ├── runner/       CucumberTestRunner (@Suite + @SelectClasspathResource("features"))
│   └── support/      DriverFactory (Chrome başlatma / kapatma)
└── resources/features/   giris, urunler, sepet, odeme (.feature)
```

- **Locator'lar yalnızca page sınıflarında** bulunur. Adım tanımları `driver.findElement(...)` çağırmaz,
  page nesnelerinin metotlarını kullanır.
- **Bekleme:** Tüm etkileşimler `WebDriverWait` + `ExpectedConditions` ile yapılır (`BasePage`).
  `Thread.sleep` kullanılmaz.
- **Başarısız senaryoda** ekran görüntüsü `target/screenshots/` altına kaydedilir ve Cucumber HTML raporuna
  eklenir (`Hooks.@After`).

## Gereksinimler

- Java 17, Maven 3.8+
- Google Chrome (sürücüyü Selenium Manager kendiliğinden indirir, elle chromedriver kurmaya gerek yok)

## Çalıştırma

```bash
mvn test                      # headless Chrome (varsayılan)
mvn test -Dheadless=false     # tarayıcıyı görerek çalıştır
```

Rapor: `target/cucumber-report.html` (tarayıcıda açın).
GitHub Actions her push'ta testleri headless Chrome ile çalıştırır. Rapor, çalışmanın **Artifacts**
bölümünden indirilebilir.
