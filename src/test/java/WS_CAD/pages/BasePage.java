package WS_CAD.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // wait is set here
    }

    // Reusable helper for wait + find
    protected WebElement waitAndFind(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Accept button helper
    public void clickAcceptIfPresent() {
        try {
            WebElement acceptButton = wait
                    .withTimeout(Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[contains(text(),'Accept')]")
                    ));
            acceptButton.click();
            System.out.println("Accept button clicked.");
        } catch (Exception e) {
            System.out.println("No Accept button found, continuing.");
        }
    }
}
