package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.base.Base_Class;
import com.interfaceelements.CheckoutInterfaceelements;
import com.pageobjectmanager.Pageobjectmanager;

public class Checkoutpage extends Base_Class implements CheckoutInterfaceelements {
    @FindBy(xpath = PlaceOrder_Xpath)
    private WebElement placeorder;
    @FindBy(xpath = Cart_Xpath)
    private WebElement cart;
    @FindBy(xpath = Name_Xpath)
    private WebElement name;
    @FindBy(xpath = Country_Xpath)
    private WebElement country;
    @FindBy(xpath = City_Xpath)
    private WebElement city;
    @FindBy(xpath = Card_Xpath)
    private WebElement card;
    @FindBy(xpath = Month_Xpath)
    private WebElement month;
    @FindBy(xpath = Year_Xpath)
    private WebElement year;
    @FindBy(xpath = Purchase_Xpath)
    private WebElement purchase;
    @FindBy(xpath = ThankYou_Xpath)
    private WebElement thankyou;
    @FindBy(xpath = ID_Xpath)
    private WebElement id;
	private WebElement ok;

    public Checkoutpage() {
        PageFactory.initElements(driver, this);
    }

    @SuppressWarnings("static-access")
	public void checkout() throws IOException, InterruptedException {
    	elementClick(placeorder);
        Thread.sleep(3000);

        passInput(name, Pageobjectmanager.getPageObjectManager().getFileReader().getDataProperty("name"));
        passInput(country, Pageobjectmanager.getPageObjectManager().getFileReader().getDataProperty("country"));
        passInput(city, Pageobjectmanager.getPageObjectManager().getFileReader().getDataProperty("city"));
        passInput(card, Pageobjectmanager.getPageObjectManager().getFileReader().getDataProperty("card"));
        passInput(month, Pageobjectmanager.getPageObjectManager().getFileReader().getDataProperty("month"));
        passInput(year, Pageobjectmanager.getPageObjectManager().getFileReader().getDataProperty("year"));
        Thread.sleep(3000);
        elementClick(purchase);

        TakeScreenshot(Pageobjectmanager.getPageObjectManager().getFileReader().getDataProperty("takeScreenshot4"));
        handeling_Alert("simple");
        elementClick(ok);
    }

	private void handeling_Alert(String string) {
		// TODO Auto-generated method stub
		
	}

	private void passInput(WebElement name2, String string) {
		// TODO Auto-generated method stub
		
	}

	private void elementClick(WebElement placeorder2) {
		// TODO Auto-generated method stub
		
	}
}