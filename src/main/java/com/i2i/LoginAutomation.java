package com.i2i;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginAutomation {

    public static void main(String[] args) throws InterruptedException {

        // ChromeDriver'ı otomatik indir ve ayarla
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // 1. Siteye git
        driver.get("https://www.saucedemo.com/");
        System.out.println("Siteye gidildi: " + driver.getTitle());

        // Sayfanın yüklenmesini bekle
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 2. Kullanıcı adı alanını bul ve doldur
        WebElement usernameField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))
        );
        usernameField.sendKeys("standard_user");
        System.out.println("Kullanıcı adı girildi.");

        // 3. Şifre alanını bul ve doldur
        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.sendKeys("secret_sauce");
        System.out.println("Şifre girildi.");

        // 4. Login butonuna tıkla
        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();
        System.out.println("Login butonuna tıklandı.");

        // 5. Giriş başarılı mı kontrol et
        Thread.sleep(2000);
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("inventory")) {
            System.out.println("GİRİŞ BAŞARILI! Yönlendirilen sayfa: " + currentUrl);
            System.out.println("Sayfa başlığı: " + driver.getTitle());
        } else {
            System.out.println("GİRİŞ BAŞARISIZ! Mevcut URL: " + currentUrl);
        }

        System.out.println("İşlem tamamlandı. Tarayıcıyı manuel kapatabilirsiniz.");
        // Tarayıcı açık kalır, SS aldıktan sonra kendin kapatırsın
    }
}