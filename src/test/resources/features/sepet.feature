# Adım tanımları: tr.edu.sakarya.bil002.ui.stepdefs.SepetAdimlari
Feature: Alışveriş sepeti
  Kullanıcı ürünleri sepete ekleyip çıkarabilmeli; sepet simgesi ve sepet sayfası her zaman
  güncel ürün sayısını göstermeli.

  Background:
    Given standart kullanıcı ile giriş yapılmıştır

  Scenario: Tek ürün sepete eklenir
    When "Sauce Labs Backpack" sepete eklenir
    Then sepet simgesinde 1 ürün görünmeli
    When sepete gidilir
    Then sepette "Sauce Labs Backpack" bulunmalı

  Scenario: Birden fazla ürün sepete eklenir
    When "Sauce Labs Backpack" sepete eklenir
    And "Sauce Labs Bike Light" sepete eklenir
    And "Sauce Labs Onesie" sepete eklenir
    Then sepet simgesinde 3 ürün görünmeli
    When sepete gidilir
    Then sepette 3 ürün bulunmalı

  Scenario: Sepetten ürün çıkarılır
    When "Sauce Labs Backpack" sepete eklenir
    And "Sauce Labs Bike Light" sepete eklenir
    And sepete gidilir
    And "Sauce Labs Backpack" sepetten çıkarılır
    Then sepette 1 ürün bulunmalı
    And sepette "Sauce Labs Bike Light" bulunmalı
    And sepet simgesinde 1 ürün görünmeli
