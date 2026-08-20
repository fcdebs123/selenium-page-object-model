package part2.com.saucedemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import part2.com.saucedemo.base.BaseTest;

public class LoginTestOrange extends BaseTest {
@Test
    public void testLoginErrorMessage(){
    loginpageorange.login("Admin","admin123");
    loginpageorange.clickLoginbutton();
    String actualMessage=loginpageorange.getErrorMessage();
    Assert.assertTrue(actualMessage.contains("Invalid credentails"));
}
}
