package com.pageobjectmodel;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.base.Base_Class;
import com.interfaceelements.Logoutinterfaceelements;
import com.pageobjectmanager.Pageobjectmanager;



public class Logoutpage extends Base_Class implements Logoutinterfaceelements {
    private static final By element = null;
	@FindBy(xpath = Logout_Xpath)
    private WebElement logout;
	private FluentWait<WebDriver> wait;

    public Logoutpage() {
        PageFactory.initElements(driver, this);
    }

    public void logout() {
        waitForElement(logout, 40);
        clickElement(logout);
    }

    private void waitForElement(WebElement logout2, int i) {
		// TODO Auto-generated method stub
		
	}

	public void LogoutPage() throws IOException {
    	Implicitwait(Pageobjectmanager.getPageObjectManager().getFileReader().getDataProperty("Implicit wait duration"));
        elementClick(logout);
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    private void Implicitwait(String dataProperty) {
		// TODO Auto-generated method stub
		
	}

	private void elementClick(WebElement logout2) {
		// TODO Auto-generated method stub
		
	}

	private void clickElement(WebElement element) {
        element.click();
    }
}