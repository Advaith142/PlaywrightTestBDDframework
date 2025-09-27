package tests;

import Base.PlaywrifgtFactory;
import Base.PlaywrightBase;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import utils.ExtentReportImpl;
import utils.ReportStrategy;
import utils.UserData;

public class LoginTest extends BaseTest {
    private BrowserContext context;
    private Page page;
    private LoginPage loginPage;
    private ReportStrategy reporter=  reporter = new ExtentReportImpl();;
    UserData user;

    @BeforeClass
    public void setup() {
        context = PlaywrifgtFactory.getContext();
        page = context.newPage();
        loginPage = new LoginPage(page);
        reporter = new ExtentReportImpl(); // Strategy pattern
    }

    @Test
    public void testLogin() {
        reporter.log("Navigating to login page");
        page.navigate("https://practicetestautomation.com/practice-test-login/");

         user = new UserData.Builder()
                .username("student")
                .password("Password123")
                .role("Password123")
                .build();

        loginPage.enterUsername(user.getUsername());
        reporter.log("enter Username");
        loginPage.enterPassword(user.getPassword());
        reporter.log("enter Password");
        loginPage.clickLogin();

        Assert.assertEquals(loginPage.getTitle(), "Logged In Successfully | Practice Test Automation");
        reporter.pass("Login successful and verified!");
    }

    @AfterClass
    public void tearDown() {
        context.close();
        PlaywrifgtFactory.close();
    }
}
