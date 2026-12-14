# Adım tanımları: tr.edu.sakarya.bil002.ui.stepdefs.GirisAdimlari
Feature: Kullanıcı girişi
  Mağaza kullanıcısı geçerli bilgilerle giriş yapabilmeli, geçersiz veya eksik bilgilerde
  anlaşılır bir hata mesajı görmeli ve oturumunu kapatabilmeli.

  Background:
    Given giriş sayfası açılır

  Scenario: Standart kullanıcı başarıyla giriş yapar
    When "standard_user" kullanıcı adı ve "secret_sauce" şifresiyle giriş yapılır
    Then ürünler sayfası görüntülenmeli
    And sayfa adresi "/inventory.html" içermeli

  Scenario Outline: Hatalı veya eksik bilgilerle giriş reddedilir
    When "<kullanici>" kullanıcı adı ve "<sifre>" şifresiyle giriş yapılır
    Then "<mesaj>" hata mesajı görüntülenmeli
    And kullanıcı giriş sayfasında olmalı

    Examples:
      | kullanici       | sifre         | mesaj                                                                     |
      | locked_out_user | secret_sauce  | Epic sadface: Sorry, this user has been locked out.                       |
      | standard_user   | yanlis_sifre  | Epic sadface: Username and password do not match any user in this service |
      |                 | secret_sauce  | Epic sadface: Username is required                                        |
      | standard_user   |               | Epic sadface: Password is required                                        |

  Scenario: Kullanıcı oturumunu kapatır
    Given "standard_user" kullanıcı adı ve "secret_sauce" şifresiyle giriş yapılır
    And ürünler sayfası görüntülenmeli
    When menüden çıkış yapılır
    Then kullanıcı giriş sayfasında olmalı
