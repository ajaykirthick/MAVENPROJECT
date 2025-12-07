package com.pageobjectmanager;

import com.pageobjectmodel.Checkoutpage;
import com.pageobjectmodel.Loginpage;
import com.pageobjectmodel.Logoutpage;
import com.pageobjectmodel.Searchproductpage;
import com.utility.FileReaderManager;

public class Pageobjectmanager {
    private FileReaderManager filereader;
    private Loginpage loginpage;
    private static Pageobjectmanager PageObjectManager;
    private Searchproductpage SearchProduct;
    private Logoutpage logout;
    private Checkoutpage checkout;

    public FileReaderManager getFileReader() {
        if (filereader == null) {
            filereader = new FileReaderManager();
        }
        return filereader;
    }

    public Loginpage getLoginPage() {
        if (loginpage == null) {
            loginpage = new Loginpage();
        }
        return loginpage;
    }

    public static Pageobjectmanager getPageObjectManager() {
        if (PageObjectManager == null) {
            PageObjectManager = new Pageobjectmanager();
        }
        return PageObjectManager;
    }

    public Searchproductpage getSearchProduct() {
        if (SearchProduct == null) {
            SearchProduct = new Searchproductpage();
        }
        return SearchProduct;
    }

    public Logoutpage getLogout() {
        if (logout == null) {
            logout = new Logoutpage();
        }
        return logout;
    }

public Checkoutpage getCheckout() {
    if (checkout == null) {
        checkout = new Checkoutpage();
    }
    return checkout;
    }
}
