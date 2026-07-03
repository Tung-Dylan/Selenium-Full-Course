package part2.saucedemo.com.test.login;

import org.testng.Assert;
import org.testng.annotations.Test;
import part2.saucedemo.com.base.BaseTest;

public class LoginTest extends BaseTest {
    @Test
    public void testLoginErrorMessage(){
        loginPage.setUsername("standard_user");
        loginPage.setPassword("xyz3400");
        loginPage.clickLoginButton();

        String actualMessage = loginPage.getErrorMessage();
        Assert.assertTrue(actualMessage.contains("Epic sadface"));
    }
}
