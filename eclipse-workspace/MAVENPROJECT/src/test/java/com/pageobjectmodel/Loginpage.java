package com.pageobjectmodel;

import java.io.IOException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.base.Base_Class;
import com.interfaceelements.Loginpageinterfaceelements;
import com.utility.FileReaderManager;

public class Loginpage extends Base_Class implements Loginpageinterfaceelements {
    @FindBy(linkText = Login_LinkText)
    private WebElement login;
    @FindBy(id = username_id)
    private WebElement username;
    @FindBy(css = password_css)
    private WebElement password;
    @FindBy(xpath = signin_xpath)
    private WebElement signin;
    @FindBy(id = title_id)
    private WebElement title;

    public Loginpage() {
        PageFactory.initElements(driver, this);
    }

    public void validLogin() throws IOException, InterruptedException {
        elementClick(login);
        passInput(username, FileReaderManager.getDataProperty("username"));
        passInput(password, FileReaderManager.getDataProperty("password"));
        elementClick(signin);
        Thread.sleep(7000);
        getText(title);
        TakeScreenshot("home");
    }

    private void elementClick(WebElement element) {
        element.click();
    }

    private void passInput(WebElement element, String value) {
        element.sendKeys(value);
    }

    private void getText(WebElement element) {
        System.out.println(element.getText());
    }
}
