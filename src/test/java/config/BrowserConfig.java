
        package config;

import com.microsoft.playwright.*;

public class BrowserConfig {

    public static Browser launchBrowser(Playwright playwright, String browserName) {

        BrowserType.LaunchOptions options =
                new BrowserType.LaunchOptions().setHeadless(false);

        switch (browserName.toLowerCase()) {

            case "firefox":
                return playwright.firefox().launch(options);

            case "webkit":
                return playwright.webkit().launch(options);

            default:
                return playwright.chromium().launch(options);
        }
    }
}

