package tests;

import framework.base.BaseTest;
import framework.config.ConfigReader;
import framework.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginSuccess(){

        LoginPage login = new LoginPage(getDriver());

        String username = ConfigReader.getInstance().getAppUsername();
        String password = ConfigReader.getInstance().getAppPassword();

        InventoryPage inventory = login.login(
                username,
                password
        );

        Assert.assertTrue(inventory.isLoaded());
    }

    @Test
    public void testLoginFail(){

        LoginPage login = new LoginPage(getDriver());

        String username = ConfigReader.getInstance().getAppUsername();

        login.loginExpectingFailure(
                username,
                "wrong"
        );

        Assert.assertTrue(login.isErrorDisplayed());
    }
}