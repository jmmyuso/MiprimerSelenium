package tests;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;

public class LoginTest {
    WebDriver driver;
    LoginPage login;

    @BeforeEach
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        login = new LoginPage(driver);
    }

    @Test
    public void loginCorrecto() {
        login.loginCompleto("standard_user", "secret_sauce");

        assertTrue(driver.getCurrentUrl().contains("inventory"), "La URL no es correcta tras el login");
    }

    @Test
    public void loginIncorrecto() {
        login.loginCompleto("user_falso", "clave_falsa");

        assertTrue(login.getErrorMessage().contains("Epic sadface"), "No apareció el mensaje de error esperado");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}