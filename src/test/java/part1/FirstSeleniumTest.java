package part1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class FirstSeleniumTest {
    WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @AfterClass
    public void tearDown(){
        //driver.quit();
        //driver.close();
    }

    @Test
    public void testLoggingIntoApp() throws InterruptedException {
//        Thread.sleep(3000);
//        WebElement username = driver.findElement(By.name("username"));
//        username.sendKeys("Admin");
//
//        var password = driver.findElement(By.name("password"));
//        password.sendKeys("admin123");
//
//        driver.findElement(By.tagName("button")).click();
//        Thread.sleep(3000);
//
//        String actualResult = driver.findElement(By.xpath("//h6[text()='Dashboard']")).getText();
//        String expectedResult = "Dashboard";
//        Assert.assertEquals(actualResult, expectedResult);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("username"))
        );
        username.sendKeys("Admin");

        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys("admin123");

        driver.findElement(By.tagName("button")).click();

        WebElement dashboard = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h6[normalize-space()='Dashboard']")
                )
        );

        Assert.assertEquals(dashboard.getText(), "Dashboard");
    }
}

