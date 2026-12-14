# Adım tanımları: tr.edu.sakarya.bil002.ui.stepdefs.UrunAdimlari
Feature: Ürün listeleme ve sıralama
  Giriş yapmış kullanıcı mağazadaki ürünleri görebilmeli ve listeyi ada veya fiyata göre
  sıralayabilmeli.

  Background:
    Given standart kullanıcı ile giriş yapılmıştır

  Scenario: Mağazadaki tüm ürünler listelenir
    Then listede 6 ürün görüntülenmeli

  Scenario Outline: Ürünler seçilen ölçüte göre sıralanır
    When ürünler "<secenek>" seçeneğine göre sıralanır
    Then ilk ürün "<ilk_urun>" olmalı
    And ürünler "<duzen>" düzeninde listelenmeli

    Examples:
      | secenek | ilk_urun                          | duzen              |
      | az      | Sauce Labs Backpack               | ada göre artan     |
      | za      | Test.allTheThings() T-Shirt (Red) | ada göre azalan    |
      | lohi    | Sauce Labs Onesie                 | fiyata göre artan  |
      | hilo    | Sauce Labs Fleece Jacket          | fiyata göre azalan |
