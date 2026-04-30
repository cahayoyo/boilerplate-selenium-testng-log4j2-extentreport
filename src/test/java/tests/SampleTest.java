package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.Helper;

public class SampleTest extends BaseTest {

    @Test
    public void testGoogleSearch() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.search("Selenium WebDriver");
        Helper.verifyContainsUrl(driver, "search", "Google Search Results");
    }
}
