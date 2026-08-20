package part2.com.saucedemo.base;

import com.saucedemo.pages.BasePage;
import com.saucedemo.pages.BasePageOrange;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.LoginPageOrange;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    protected WebDriver driver;
    //protected BasePage basePage;
    protected BasePageOrange basepageorange;

    //protected LoginPage loginPage;
    //private String url="https://www.saucedemo.com/";
    protected LoginPageOrange loginpageorange;
    private String url="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

    @BeforeClass
    public void setUP(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
        basepageorange=new BasePageOrange(driver);
        //basePage.setDriver(driver);

        basepageorange=new BasePageOrange(driver);

        //loginPage=new LoginPage();
        loginpageorange=new LoginPageOrange(driver);
        //
        //loginPage.
    }
    @AfterClass
    public void tearDown(){
        driver.quit();
    }
}
