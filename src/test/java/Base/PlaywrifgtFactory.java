package Base;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;

public class PlaywrifgtFactory {



    private static Playwright playwright;
    private static Browser browser;

    private PlaywrifgtFactory() {}  // private constructor → Singleton

    // Singleton Playwright instance
    public static Playwright getPlaywright() {
        if (playwright == null) {
            playwright = Playwright.create();
        }
        return playwright;
    }

    // Factory method to create browser instance
    public static Browser getBrowser(String browserType, boolean headless) {
        if (browser == null) {
            BrowserType type;
            switch (browserType.toLowerCase()) {
                case "firefox": type = getPlaywright().firefox(); break;
                case "webkit":  type = getPlaywright().webkit();  break;
                default:        type = getPlaywright().chromium();
            }
            browser = type.launch(new BrowserType.LaunchOptions().setHeadless(headless));
        }
        return browser;
    }

    // Create new context for test isolation
    public static BrowserContext getContext() {
        return getBrowser("chromium", false).newContext();
    }

    public static void close() {
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}
