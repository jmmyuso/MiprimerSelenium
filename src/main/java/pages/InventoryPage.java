package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    WebDriver driver;


    By btnAddBackpack = By.id("add-to-cart-sauce-labs-backpack");
    By btnAddBikeLight = By.id("add-to-cart-sauce-labs-bike-light");
    By cartBadge = By.className("shopping_cart_badge");
    By btnRemoveBackpack = By.id("remove-sauce-labs-backpack");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }



    public void añadirMochila() {
        driver.findElement(btnAddBackpack).click();
    }

    public void añadirLuzBici() {
        driver.findElement(btnAddBikeLight).click();
    }


    public String obtenerTextoCarrito() {
        return driver.findElement(cartBadge).getText();
    }


    public boolean botonRemoveVisible() {
        return driver.findElement(btnRemoveBackpack).isDisplayed();
    }
}