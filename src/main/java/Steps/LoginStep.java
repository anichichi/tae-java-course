package Steps;

import Pages.LoginPage;
import org.openqa.selenium.WebDriver;

public class LoginStep {

    private final LoginPage loginPage;

    public LoginStep(WebDriver driver) {
        this.loginPage = new LoginPage(driver);
    }

    public void loginAs(String username, String password) {
        System.out.println("[LOGIN] username = " + username);
        System.out.println("[LOGIN] password = " + password);
        loginPage.login(username, password);
    }

    public boolean isLoginErrorShown() {
        return loginPage.isErrorDisplayed();
    }

    public String getErrorText() {
        return loginPage.getErrorMessage();
    }
}