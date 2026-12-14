# Adım tanımları: tr.edu.sakarya.bil002.ui.stepdefs.OdemeAdimlari
Feature: Ödeme ve sipariş
  Sepetindeki ürünleri satın almak isteyen kullanıcı teslimat bilgilerini eksiksiz girmeli;
  sipariş özetinde doğru ara toplamı görmeli ve siparişi tamamlayabilmeli.

  Background:
    Given standart kullanıcı ile giriş yapılmıştır

  Scenario: Tek ürünlük sipariş başarıyla tamamlanır
    Given "Sauce Labs Backpack" sepete eklenir
    And sepete gidilir
    And ödemeye geçilir
    When teslimat bilgileri ad "Taha", soyad "Odabaş", posta kodu "54050" olarak girilir
    Then sipariş özetinde ara toplam 29.99 dolar olmalı
    When sipariş tamamlanır
    Then "Thank you for your order!" onay mesajı görüntülenmeli

  Scenario: İki ürünün ara toplamı doğru hesaplanır
    Given "Sauce Labs Backpack" sepete eklenir
    And "Sauce Labs Bike Light" sepete eklenir
    And sepete gidilir
    And ödemeye geçilir
    When teslimat bilgileri ad "Taha", soyad "Odabaş", posta kodu "54050" olarak girilir
    Then sipariş özetinde ara toplam 39.98 dolar olmalı

  Scenario Outline: Eksik teslimat bilgisiyle devam edilemez
    Given "Sauce Labs Bolt T-Shirt" sepete eklenir
    And sepete gidilir
    And ödemeye geçilir
    When teslimat bilgileri ad "<ad>", soyad "<soyad>", posta kodu "<posta>" olarak girilir
    Then ödeme formunda "<mesaj>" hatası görüntülenmeli

    Examples:
      | ad   | soyad  | posta | mesaj                          |
      |      | Odabaş | 54050 | Error: First Name is required  |
      | Taha |        | 54050 | Error: Last Name is required   |
      | Taha | Odabaş |       | Error: Postal Code is required |
