package com.nipaminfotech.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.nipaminfotech.base.BaseTest;
import com.nipaminfotech.pages.CustomerPage;
import com.nipaminfotech.pages.LoginPage;

public class AddCustomerTest extends BaseTest {

    @DataProvider
    public Object[][] data() {
        return new Object[][]{
                {"Pant Automation", "pant.auto@gmail.com"}
        };
    }

    @Test(dataProvider = "data")
    public void addCustomerTest(String name, String email) {
        LoginPage lp = new LoginPage(driver);
        lp.login("9519519519", "12345678");

        CustomerPage cp = new CustomerPage(driver);

        cp.openCustomer();
        cp.addCustomer(name, email);

        Assert.assertTrue(cp.getToastMessage().toLowerCase().contains("success"));
    }
}
