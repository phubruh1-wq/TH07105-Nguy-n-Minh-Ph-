package sof3041;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

@Tag("selenium")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class VitimexSeleniumTest {

    private static WebDriver driver;
    private static WebDriverWait wait;

    // Tài khoản dùng chung cho đăng ký + đăng nhập (email duy nhất mỗi lần chạy)
    private static final String EMAIL = "sv" + System.currentTimeMillis() + "@gmail.com";
    private static final String PASSWORD = "Test@12345";
    private static final String HO = "Nguyen";
    private static final String TEN = "Van A";

    @BeforeAll
    static void khoiTao() {
        driver = new ChromeDriver();   // Selenium Manager tự tải chromedriver
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @AfterAll
    static void dong() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @Order(1)
    void dangKyTaiKhoan() {
        driver.get("https://vitimex.com.vn/account/register");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("lastName"))).sendKeys(HO);
        driver.findElement(By.id("firstName")).sendKeys(TEN);
        driver.findElement(By.id("email")).sendKeys(EMAIL);
        driver.findElement(By.id("password")).sendKeys(PASSWORD);
        driver.findElement(By.cssSelector("button[type='submit'], input[type='submit']")).click();

        // Đăng ký thành công thường chuyển sang trang tài khoản / trang chủ
        wait.until(d -> !d.getCurrentUrl().contains("register"));
        assertFalse(driver.getCurrentUrl().contains("register"), "Đăng ký không thành công");
    }

    @Test
    @Order(2)
    void dangNhapLai() {
        // Đăng xuất (xóa cookie) để chắc chắn đăng nhập lại từ đầu
        driver.manage().deleteAllCookies();
        driver.get("https://vitimex.com.vn/account/login");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email"))).sendKeys(EMAIL);
        driver.findElement(By.id("password")).sendKeys(PASSWORD);
        driver.findElement(By.cssSelector("button[type='submit'], input[type='submit']")).click();

        wait.until(d -> !d.getCurrentUrl().contains("login"));
        assertFalse(driver.getCurrentUrl().contains("login"), "Đăng nhập không thành công");
    }
}
