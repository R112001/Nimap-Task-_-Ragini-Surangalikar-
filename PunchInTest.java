package com.nipaminfotech.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.nipaminfotech.base.BaseTest;
import com.nipaminfotech.pages.DashboardPage;
import com.nipaminfotech.pages.LoginPage;

public class PunchInTest extends BaseTest {

    @Test
    public void punchInValidation() {
        LoginPage lp = new LoginPage(driver);
        lp.login("test.user@nimapinfotech.com", "Test@123");

        DashboardPage dp = new DashboardPage(driver);
        dp.clickPunchIn();

        String toast = dp.getToast();
        Assert.assertTrue(toast.toLowerCase().contains("success"));
    }
}