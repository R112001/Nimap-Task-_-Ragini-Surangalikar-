package com.nipaminfotech.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.nipaminfotech.base.BaseTest;
import com.nipaminfotech.pages.LoginPage;

public class LoginTest extends BaseTest {

    @DataProvider
    public Object[][] loginData() {
        return new Object[][]{
                {"9519519519", "12345678"}
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String user, String pass) {
        LoginPage lp = new LoginPage(driver);
        lp.login(user, pass);

        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }
}
