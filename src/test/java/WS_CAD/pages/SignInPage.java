package WS_CAD.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignInPage extends BasePage {

    // Locators
    private static final By SIGN_IN_BTN = By.xpath("//span[contains(text(),'Sign in')]");
    private static final By EMAIL_INPUT = By.cssSelector("input[data-testid='emailInput']");
    private static final By PASSWORD_INPUT = By.cssSelector("input[formcontrolname='password']");
    private static final By LOGIN_BTN = By.xpath("//*[text()=' Sign in ']");
    private static final By USER_MENU = By.cssSelector("span[data-testid='userName']");
    private static final By SIGN_OUT_BTN = By.cssSelector("button[data-testid='userMenuSignOut']");

    public SignInPage(WebDriver driver) {
        super(driver);
    }

    // Sign In action
    public void signIn(String email, String password) {
        waitAndFind(SIGN_IN_BTN).click();
        clickAcceptIfPresent(); // Sometimes Accept button appears when opening the Sign In popup
        waitAndFind(EMAIL_INPUT).sendKeys(email);
        waitAndFind(PASSWORD_INPUT).sendKeys(password);
        waitAndFind(LOGIN_BTN).click();
        clickAcceptIfPresent(); // Accept button may also appear after login
        System.out.println("User signed in successfully.");
    }

    // Sign Out action
    public void signOut() {
        waitAndFind(USER_MENU).click();
        waitAndFind(SIGN_OUT_BTN).click();
        System.out.println("User signed out successfully.");
    }
}
