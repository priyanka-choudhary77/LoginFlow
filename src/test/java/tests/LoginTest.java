package tests;

import org.example.pages.loginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends BaseTest {

    loginPage lp;

    @DataProvider(name = "loginScenarios")
    public Object[][] getTestData() {
        return new Object[][]{

                {"Valid Admin", "admin@shophub.com", "admin123", true, ""},
                {"Valid User", "user@example.com", "user123", true, ""},
                {"Invalid Pass", "admin@shophub.com", "wrong123", false, "Please enter a valid email address"},
                {"Empty Email", "", "admin123", false, "Please enter a valid email address"},
                {"Short Pass", "user@example.com", "123", false, "Please enter a valid email address"}
        };
    }

    @Test(dataProvider = "loginScenarios")
    public void verifyLoginFunctionality(String desc, String email, String pass,
                                         boolean isSuccess, String errorMsg) {

        // Initialize Page Object
        lp = new loginPage(getPage());

        // Navigate
        getPage().navigate("https://bugbash.syook.com/");

        // Perform login
        lp.login(email, pass);

        if (isSuccess) {

            assertThat(getPage().locator("a.logo")).isVisible();

        } else {

            String actualError = lp.getErrorMessage();

            System.out.println("Scenario: " + desc);
            System.out.println("Actual error message: " + actualError);

            Assert.assertTrue(
                    actualError.toLowerCase().contains(errorMsg.toLowerCase()),
                    "Expected error '" + errorMsg + "' but got '" + actualError + "'"
            );
        }
    }
}