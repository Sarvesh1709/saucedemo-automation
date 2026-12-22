package tests;

import base.BaseTest;
import base.DriverFactory;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

import java.util.List;

public class LoginTest extends BaseTest {
    @Test
    public void validLogin(){
        new LoginPage(DriverFactory.get()).loginAs("standard_user", "secret_sauce");

        InventoryPage inventory = new InventoryPage(DriverFactory.get());
        Assert.assertEquals(inventory.getTitle(), "Products");
        List<String> names = new InventoryPage(DriverFactory.get()).getInventoryTitle();
        Assert.assertEquals(names.size(), 6);
        Assert.assertTrue(names.containsAll(List.of(
                "Sauce Labs Backpack",
                "Sauce Labs Bike Light",
                "Sauce Labs Bolt T-Shirt",
                "Sauce Labs Fleece Jacket",
                "Sauce Labs Onesie",
                "Test.allTheThings() T-Shirt (Red)"
        )));
    }

    @Test
    public void getErrorMessage(){
        LoginPage login = new LoginPage(DriverFactory.get());
        login.loginAs("standard_user", "12345678");

        Assert.assertEquals(login.getErrorMessage(),"Epic sadface: Username and password do not match any user in this service");
    }

}
