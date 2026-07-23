package test;

import base.base;
import Data.Data;
import Steps.LoginStep;
import org.testng.Assert;

public class Test extends base {

    @org.testng.annotations.Test(priority = 3)
    public void fakerUserCannotLogin() {
        Data.User user = Data.randomUser();

        LoginStep loginStep = new LoginStep(driver);
        loginStep.loginAs(user.username(), user.password());

        Assert.assertTrue(loginStep.isLoginErrorShown(),
                "Faker user-ით login-ს error უნდა დაებრუნებინა");
        Assert.assertTrue(loginStep.getErrorText().contains("do not match"),
                "error message-ის ტექსტი არ ემთხვევა რასაც ველოდით");
    }
}