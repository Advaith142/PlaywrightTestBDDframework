package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPage {

    public Page page;

    // Locators
//    public   Locator usernameInput=
//    public   Locator passwordInput=
//    public   Locator loginButton= ;;


    // Constructor
    public LoginPage(Page page) {
        this.page = page;
    }

    // Actions
    public void enterUsername(String username) {
        page.locator("#username").fill(username);
    }

    public void enterPassword(String password) {
        page.locator("#password").fill(password);
    }

    public void clickLogin() {
        page.locator("#submit").click();
    }

    public String getTitle() {
        return page.title();
    }
}
