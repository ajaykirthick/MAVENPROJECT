package com.runner;

import java.io.IOException;
import com.base.Base_Class;
import com.pageobjectmanager.Pageobjectmanager;
import com.utility.FileReaderManager;

public class Testclass extends Base_Class {
    public static void main(String[] args) throws IOException, InterruptedException {
        Pageobjectmanager.getPageObjectManager().getFileReader();
        launchBrowser(FileReaderManager.getDataProperty("browser"));
        Pageobjectmanager.getPageObjectManager().getFileReader();
        launchUrl(FileReaderManager.getDataProperty("url"));
        Pageobjectmanager.getPageObjectManager().getLoginPage().validLogin();
        Pageobjectmanager.getPageObjectManager().getSearchProduct().searchProduct();
        Pageobjectmanager.getPageObjectManager().getCheckout().checkout();
        Pageobjectmanager.getPageObjectManager().getLogout().logout();
    }

	
}