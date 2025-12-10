package tests;

import io.qameta.allure.*;
import base.BaseTest;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.annotations.Listeners;
import pages.LoginPage;
import org.testng.annotations.Test;

@Epic("Login")
@Listeners({AllureTestNg.class})

public class LoginTest extends BaseTest {

    @Test(description = "Verify login functionality")
    @Description("Test to verify user can log in with valid credentials")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Title of Login Page")
    public void verfiyLoginWithValidData() {

        LoginPage loginPage = new LoginPage(driver);
        Allure.step("Login with valid credentials");
        loginPage.loginWithValidCredentials();


    }

}
