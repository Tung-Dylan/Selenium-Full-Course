package part3_4.com.demoqa.test.part4.interactions;

import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class KeyboardTest extends BaseTest {

    @Test
    public void testApplicationUsingKeyBoard() throws InterruptedException{
        var textBoxPage = homePage.goToElements().clickTextBox();
        textBoxPage.setFullName("Nguyen Minh Tung");
        textBoxPage.setEmail("nmtung1601@gmail.com");
        textBoxPage.setCurrentAddress("1234 Selenium Java");
        textBoxPage.setCurrentAddress("Suite 3400");

        textBoxPage.clickSubmitButton();
        String actualAddress = textBoxPage.getCurrentAddress();
        Assert.assertTrue(actualAddress.contains("Suite 3400"), "\nActual Address Does Not Match");
    }
}
