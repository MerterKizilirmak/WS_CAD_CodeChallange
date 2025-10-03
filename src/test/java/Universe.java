package WS_CAD;

import WS_CAD.pages.BasePage;
import WS_CAD.pages.SignInPage;
import WS_CAD.pages.SearchPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class Universe {

    /*Hardcoding credentials such as email and password directly
    into the test code is a security risk. A more professional approach
    is to read these values from a config.properties file or through environment variables.
    However, since this test is currently being run by you alone and is not connected
    to a CI/CD process, I am leaving it as is for the sake of practicality.*/

    // Test data
    private static final String TEST_EMAIL = "merter.emk@gmail.com";
    private static final String TEST_PASSWORD = "Merter123.";
    private static final String SEARCH_KEYWORD = "123";

    @Test
    public void changeLanguageAndSignIn() {

        System.setProperty("webdriver.chrome.driver", "src/test/resources/chromedriver.exe");

        // Set download folder
        String downloadPath = System.getProperty("user.dir") + "\\target\\downloads";
        File downloadDir = new File(downloadPath);

        if (!downloadDir.exists()) {
            downloadDir.mkdirs();
        }

        // Clean old files before test
        if (downloadDir.exists()) {
            File[] oldFiles = downloadDir.listFiles();
            if (oldFiles != null) {
                for (File f : oldFiles) {
                    f.delete();
                }
            }
            System.out.println("Old files have been removed.");
        }

        // ChromeOptions settings
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-features=Translate");
        options.addArguments("--lang=en-US");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadPath);
        prefs.put("download.prompt_for_download", false);
        prefs.put("download.directory_upgrade", true);
        prefs.put("safebrowsing.enabled", true);
        options.setExperimentalOption("prefs", prefs);

        // Launch Chrome
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.wscaduniverse.com/welcome");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Handle first Accept button if it appears
        BasePage basePage = new BasePage(driver);
        basePage.clickAcceptIfPresent();

        try {
            // Sign In process
            SignInPage signInPage = new SignInPage(driver);
            signInPage.signIn(TEST_EMAIL, TEST_PASSWORD);

            // Search and download process
            SearchPage searchPage = new SearchPage(driver);
            searchPage.clearDownloadFolder(downloadDir);
            searchPage.searchAndDownload(SEARCH_KEYWORD, downloadDir);

            // Sign Out process
            signInPage.signOut();

            System.out.println("Test completed successfully.");

        } finally {
            // driver.quit(); // Uncomment if you want to close the browser after test
        }
    }
}
