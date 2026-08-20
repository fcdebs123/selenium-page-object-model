package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageOrange extends BasePageOrange {
    private By username=By.name("Username");
    private By password=By.name("password");
    private By loginButton=By.tagName("button");
    private By errorMessage=By.className("oxd-text oxd-text--p oxd-alert-content-text");

    public LoginPageOrange(WebDriver driver){
        super(driver);
    }

    public void login(String user,String pass){
        set(username,user);
        set(password,pass);
        click(loginButton);
    }
    public String getErrorMessage(){
        return find(errorMessage).getText();
    }
    public ProductsPageOrange clickLoginbutton(){
        click(loginButton);
        return new ProductsPageOrange(driver);
    }
}
