package tests;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import pages.InventoryPage;

public class InventoryTest {
    WebDriver driver;
    LoginPage login;
    InventoryPage inventory;

    @BeforeEach
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        // Iniciamos sesión primero para llegar a la página de productos
        login = new LoginPage(driver);
        login.loginCompleto("standard_user", "secret_sauce");

        // Inicializamos la página de inventario
        inventory = new InventoryPage(driver);
    }

    @Test
    public void anadirUnProductoAlCarrito() {
        inventory.añadirMochila();
        // Comprobamos que el contador es "1"
        assertEquals("1", inventory.obtenerTextoCarrito());
    }

    @Test
    public void anadirDosProductosAlCarrito() {
        inventory.añadirMochila();
        inventory.añadirLuzBici();
        // Comprobamos que el contador es "2"
        assertEquals("2", inventory.obtenerTextoCarrito());
    }

    @Test
    public void botonCambiaTrasAnadirProducto() {
        inventory.añadirMochila();
        // Comprobamos que el botón de "Remove" ahora existe
        assertTrue(inventory.botonRemoveVisible(), "El botón no cambió a Remove");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
