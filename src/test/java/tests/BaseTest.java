package tests;

import Base.PlaywrifgtFactory;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import pages.LoginPage;
import utils.ExtentReportImpl;
import utils.ReportStrategy;
import utils.UserData;

public class BaseTest {
    public BrowserContext context;
    public Page page;
    public LoginPage loginPage;
    public ReportStrategy reporter;
    UserData user;

//    @BeforeClass
    public void setup() {
        context = PlaywrifgtFactory.getContext();
        page = context.newPage();
        loginPage = new LoginPage(page);
        reporter = new ExtentReportImpl(); // Strategy pattern
    }


}
