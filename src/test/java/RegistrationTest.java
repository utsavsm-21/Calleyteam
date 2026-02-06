import org.testng.annotations.Test;
import pompages.RegistrationPage;

public class RegistrationTest extends BaseClass {

    @Test
    public void userRegistration() throws Exception {
        loadConfig();
        launchBrowser();

        driver.get("https://app.getcalley.com/registration.aspx");

        RegistrationPage rp = new RegistrationPage(driver);
        rp.registerUser(
                prop.getProperty("name"),
                prop.getProperty("email"),
                prop.getProperty("phone"),
                prop.getProperty("password")
        );

        Thread.sleep(3000);
        quitBrowser();
    }
}
