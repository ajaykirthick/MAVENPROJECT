package com.pageobjectmodel;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.pageobjectmanager.Pageobjectmanager;

import com.base.Base_Class;
import com.interfaceelements.Searchproductinterfaceelements;

public class Searchproductpage extends Base_Class implements Searchproductinterfaceelements {
    @FindBy(xpath = laptop_xpath)
    private WebElement laptop;

    @FindBy(linkText = model_LinkText)
    private WebElement model;

    @FindBy(xpath = addcart_xpath)
    private WebElement cart;

    public void SearchProductPage() {
        PageFactory.initElements(driver, this);
    }

    public void searchProduct() throws InterruptedException {
    	elementClick(laptop);
    	elementClick(model);
        Thread.sleep(3000);
        elementClick(cart);

        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

	private void elementClick(WebElement cart2) {
		// TODO Auto-generated method stub
		
	}}

	