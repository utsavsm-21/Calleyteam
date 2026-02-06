package pompages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CSVUploadPage {

    WebDriver driver;

    public CSVUploadPage(WebDriver driver) {
        this.driver = driver;
    }

    By uploadInput = By.id("fileUpload");
    By importBtn = By.id("btnImport");

    public void uploadCSV(String path) {
        driver.findElement(uploadInput).sendKeys(path);
        driver.findElement(importBtn).click();
    }
}
