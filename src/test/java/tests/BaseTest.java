        package tests;

import com.microsoft.playwright.*;
import config.BrowserConfig;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.nio.file.Paths;

public class BaseTest {

    protected ThreadLocal<Playwright> playwright = new ThreadLocal<>();
    protected ThreadLocal<Browser> browser = new ThreadLocal<>();
    protected ThreadLocal<BrowserContext> context = new ThreadLocal<>();
    protected ThreadLocal<Page> page = new ThreadLocal<>();

    protected Page getPage() {
        return page.get();
    }

    @Parameters("browser")
    @BeforeMethod
    public void setup(@Optional("chromium") String browserName) {

        Playwright pw = Playwright.create();
        playwright.set(pw);

        Browser br = BrowserConfig.launchBrowser(pw, browserName);
        browser.set(br);

        BrowserContext ctx = br.newContext(
                new Browser.NewContextOptions()
                        .setRecordVideoDir(Paths.get("videos/"))
        );

        context.set(ctx);
        page.set(ctx.newPage());
    }

    @AfterMethod
    public void teardown(ITestResult result) {

        if (ITestResult.FAILURE == result.getStatus()) {
            getPage().screenshot(
                    new Page.ScreenshotOptions()
                            .setPath(Paths.get("screenshots/" + result.getName() + ".png"))
            );
        }

        context.get().close();
        browser.get().close();
        playwright.get().close();
    }
}
