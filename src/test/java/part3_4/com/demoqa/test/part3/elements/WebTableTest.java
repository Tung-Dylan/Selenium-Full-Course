package part3_4.com.demoqa.test.part3.elements;

import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

import static com.base.BasePage.delay;

public class WebTableTest extends BaseTest {

    private String email;
    private String expectedAge;

    @Test
    public void testWebTable(){
        email = "alden@example.com";
        expectedAge = "34";

        var webTablePage = homePage.goToElements().clickWebTables();
        delay(3000);
        webTablePage.clickEdit(email);
        webTablePage.setAge("34");
        webTablePage.clickSubmitButton();

        String actualAge = webTablePage.getTableAge(email);
        Assert.assertEquals(actualAge, expectedAge, "\n Actual And Expected Age Do Not Match! \n");
        delay(3000);
    }
}
