package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPageOrange extends BasePageOrange {
    private By productsHeader=By.tagName("h6");

    public ProductsPageOrange(WebDriver driver){
        super(driver);
    }

    public boolean isProductHeaderDisplayed(){
        return find(productsHeader).isDisplayed();
    }

}
