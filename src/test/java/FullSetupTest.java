import org.testng.annotations.Test;
import pompages.LoginPage;
import pompages.AgentPage;
import pompages.CSVUploadPage;

public class FullSetupTest extends BaseClass {

    @Test
    public void fullSetupFlow() throws Exception {
        loadConfig();
        launchBrowser();

        LoginPage lp = new LoginPage(driver);
        lp.login(prop.getProperty("email"), prop.getProperty("password"));

        Thread.sleep(3000);

        AgentPage ap = new AgentPage(driver);
        ap.addAgent(
                prop.getProperty("agentName"),
                prop.getProperty("agentEmail"),
                prop.getProperty("agentPhone")
        );

        CSVUploadPage cp = new CSVUploadPage(driver);
        cp.uploadCSV(prop.getProperty("csvPath"));

        Thread.sleep(3000);
        quitBrowser();
    }
}
