package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;


    By txt_username = By.id("user-name");
    By txt_password = By.id("password");
    By btn_login = By.id("login-button");
    By msg_error = By.cssSelector("h3[data-test='error']");


    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }


    public void enterUsername(String user) {
        driver.findElement(txt_username).sendKeys(user);
    }

    public void enterPassword(String pass) {
        driver.findElement(txt_password).sendKeys(pass);
    }

    public void clickLogin() {
        driver.findElement(btn_login).click();
    }


    public void loginCompleto(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }

    public String getErrorMessage() {
        return driver.findElement(msg_error).getText();
    }
}