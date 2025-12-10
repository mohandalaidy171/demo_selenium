package pages;
import io.qameta.allure.*;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import utils.ScreenshotUtil;

import java.io.ByteArrayInputStream;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);
    }



    @FindBy(xpath = "//a[@data-testid='navbar-login']")
    WebElement loginIcon;
    @FindBy(xpath = "//input[@data-testid='username-textbox']")
    WebElement usernnameInpt;

    @FindBy(xpath = "//input[@data-testid='password-textbox']")
    WebElement passwordInput;
    @FindBy(xpath = "//button[@data-testid='login-button']")
    WebElement submitButton;

    @FindBy(xpath = "//a[@data-testid='navbar-logout']")
    WebElement actualRes;
    @Step("Login with valid credentials")
    public void loginWithValidCredentials() {
        try {
            Allure.step("Click logout if already logged in", () -> clickLogout());
            Allure.step("Enter username", () -> enterUsername());
            Allure.step("Enter password", () -> enterPassword());
            Allure.step("Click on Submit button", () -> clickOnSubmitButton());
            Allure.step("Check login result", () -> checkResult());

        } catch (RuntimeException e) {
            byte[] screenshotBytes = ScreenshotUtil.captureScreenshotBytes(driver,
                    "Login_Failure_" + System.currentTimeMillis());

            Allure.addAttachment("Screenshot on failure", "image/png",
                    new ByteArrayInputStream(screenshotBytes), "png");


            throw new RuntimeException("Login failed: " + e.getMessage(), e);
        }
    }
    @Step("click icon")
    public void clickLogout(){
        clickElement(loginIcon);
    }
    @Step("username input")
    public void enterUsername(){
        sendText(passwordInput, "test");
    }
    @Step("password input")
    public void enterPassword(){
        sendText(usernnameInpt, "test");
    }
    @Step("clickOnSubmitButton")
    public void clickOnSubmitButton(){
        clickElement(submitButton);    }
    public void checkResult(){
        boolean isDisplayed = actualRes.isDisplayed();
        Assert.assertTrue(isDisplayed, "Logout icon should be visible after login");
         }






}
