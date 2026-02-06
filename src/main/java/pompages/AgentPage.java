package pompages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AgentPage {

    WebDriver driver;

    public AgentPage(WebDriver driver) {
        this.driver = driver;
    }

    By addAgentBtn = By.id("addAgent");
    By name = By.id("agentName");
    By email = By.id("agentEmail");
    By phone = By.id("agentPhone");
    By saveBtn = By.id("saveAgent");

    public void addAgent(String n, String e, String p) {
        driver.findElement(addAgentBtn).click();
        driver.findElement(name).sendKeys(n);
        driver.findElement(email).sendKeys(e);
        driver.findElement(phone).sendKeys(p);
        driver.findElement(saveBtn).click();
    }
}
