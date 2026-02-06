package pompages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {

    WebDriver driver;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    By name = By.id("txtName");
    By email = By.id("txtEmail");
    By phone = By.id("txtMobile");
    By password = By.id("txtPassword");
    By registerBtn = By.id("btnRegister");

    public void registerUser(String n, String e, String p, String pass) {
        driver.findElement(name).sendKeys(n);
        driver.findElement(email).sendKeys(e);
        driver.findElement(phone).sendKeys(p);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(registerBtn).click();
    }
}
