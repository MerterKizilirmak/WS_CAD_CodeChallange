package WS_CAD.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.File;
import java.time.Duration;

public class SearchPage extends BasePage {

    // Locators
    private static final By SEARCH_INPUT = By.cssSelector("input[data-testid='searchInput']");
    private static final By DOWNLOAD_ICON = By.xpath("//mat-icon[text()='download']");
    private static final By DOWNLOAD_STEP_BTN = By.xpath("//span[text()='Download STEP']");

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    // Clear old downloaded files
    public void clearDownloadFolder(File downloadDir) {
        if (downloadDir.exists()) {
            File[] oldFiles = downloadDir.listFiles();
            if (oldFiles != null) {
                for (File f : oldFiles) {
                    f.delete();
                }
            }
            System.out.println("Old files have been deleted.");
        }
    }

    // Search and download
    public void searchAndDownload(String keyword, File downloadDir) {
        // Enter search keyword
        waitAndFind(SEARCH_INPUT).sendKeys(keyword);
        waitAndFind(SEARCH_INPUT).sendKeys(Keys.ENTER);

        // Wait until results are loaded
        wait.withTimeout(Duration.ofSeconds(30))
                .until(ExpectedConditions.numberOfElementsToBeMoreThan(DOWNLOAD_ICON, 0));

        // Click download icon
        waitAndFind(DOWNLOAD_ICON).click();

        // Click "Download STEP" button
        waitAndFind(DOWNLOAD_STEP_BTN).click();

        // Wait until the file is downloaded
        wait.withTimeout(Duration.ofSeconds(30)).until(d -> {
            File[] files = downloadDir.listFiles((dir, name) -> name.toLowerCase().endsWith(".stp"));
            return files != null && files.length > 0 && files[0].length() > 0;
        });

        File[] files = downloadDir.listFiles((dir, name) -> name.toLowerCase().endsWith(".stp"));
        if (files != null && files.length > 0) {
            System.out.println("File downloaded: " + files[0].getName() + " (" + files[0].length() + " bytes)");
        } else {
            System.out.println("File download failed.");
        }
    }
}
