package com.juaracoding.labs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

public class InventoryTest {

    WebDriver driver;
    String baseUrl = "https://www.saucedemo.com/";

    // --- Setup ---
    @BeforeMethod
    public void setUp() {
        // Pastikan ChromeDriver sudah terkonfigurasi di sistem path atau gunakan

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        // Mengatur implicit wait untuk menangani elemen yang loading
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(baseUrl);
    }

    // --- Test Case Implementation ---
    // Test Case ID: TC_INV_003

    @Test
    public void verifyAddToCartFunctionality() {
        // --- Pre Condition & Step 1: Login ke aplikasi ---
        System.out.println("Step 1: Login dengan standard_user");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Verifikasi sederhana bahwa login berhasil dan berada di halaman inventory
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory.html"), "Gagal login atau tidak berada di halaman inventory");

        // --- Step 2: Klik tombol "Add to Cart" pada produk pertama ---
        // Produk pertama biasanya adalah "Sauce Labs Backpack"
        System.out.println("Step 2: Klik Add to Cart pada produk pertama (Backpack)");
        // Menggunakan ID spesifik untuk tombol add to cart produk pertama
        WebElement addToCartButton = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
        addToCartButton.click();

        // --- Expected Result Verification (Assertions) ---

        // Assertion 1: Ikon keranjang menunjukkan angka 1
        System.out.println("Verifikasi: Cek ikon keranjang menunjukkan angka 1");
        WebElement cartBadge = driver.findElement(By.className("shopping_cart_badge"));
        String badgeText = cartBadge.getText();
        Assert.assertEquals(badgeText, "1", "Jumlah di ikon keranjang tidak sesuai!");

        // Assertion 2: Tombol berubah jadi "Remove"
        System.out.println("Verifikasi: Cek tombol berubah menjadi 'Remove'");

        WebElement removeButton = driver.findElement(By.id("remove-sauce-labs-backpack"));
        String buttonText = removeButton.getText();
        Assert.assertEquals(buttonText, "Remove", "Teks tombol tidak berubah menjadi 'Remove'!");
    }

    // --- Teardown ---
    @AfterMethod
    public void tearDown() {
        // Menambahkan jeda 3 detik agar Anda bisa melihat browser
        System.out.println("Test selesai. Browser akan ditutup dalam 3 detik...");
        try {
            Thread.sleep(3000); // Jeda 3 detik (3000 milidetik)
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Menutup browser setelah test selesai
        if (driver != null) {
            driver.quit();
        }
    }
}