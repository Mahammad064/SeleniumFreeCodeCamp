package part1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Wait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class FirstSeleniumTest {

    WebDriver driver;


    @BeforeClass
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://amanat-osondemand.orangehrm.com/auth/login");
    }

//    @AfterClass
//    public void tearDown(){
//        driver.quit();
//    }

    @Test
    public void testLoggingIntoApplication() throws InterruptedException {
        Thread.sleep(20000);
        WebElement username = driver.findElement(By.xpath("//input[@name = 'username']"));
        username.sendKeys("Admin");

        var password = driver.findElement(By.xpath("//input[@name = 'password']"));
        password.sendKeys("G31sGN@@@pCy");

        driver.findElement(By.tagName("button")).click();
        Thread.sleep(5000);
        String actualResult = driver.findElement(By.xpath("//span//h6[.='Dashboard']")).getText();
        String expectedResult = "Dashboard";
        Assert.assertEquals(actualResult, expectedResult);
    }

}


