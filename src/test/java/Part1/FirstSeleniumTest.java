package Part1;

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
    public void setup(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }
    @AfterClass
    public void tearDown(){
        //driver.quit();

    }
    @Test
    public void testLoggingIntoApllication() throws InterruptedException {
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
       WebElement username= wait.until(ExpectedConditions.presenceOfElementLocated(By.name("username")));
       username.sendKeys("Admin");

       var password=driver.findElement(By.name("password"));
       password.sendKeys("admin123");

       //driver.findElement(By.name("password")).sendKeys("admin123");

       driver.findElement(By.tagName("button")).click();

       Thread.sleep(2000);


        WebElement heading= wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("h6")));
        String actualResult= heading.getText();

       String expectedResult="Dashboard";
       Assert.assertEquals(actualResult,expectedResult);

    }

}
