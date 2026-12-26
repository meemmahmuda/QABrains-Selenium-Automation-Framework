package Test;

import org.testng.annotations.Test;

import Base.base;
import pages.LoginPage;

public class loginTest extends base {

    @Test(priority = 1)
    public void validLogin() throws InterruptedException {

        LoginPage login = new LoginPage(driver);

        login.validLogin(
                dataProp.getProperty("loginEmail"),
                dataProp.getProperty("loginPassword")
        );
        Thread.sleep(5000);
    }


    @Test(priority = 2)
    public void emptyFieldLogin() throws InterruptedException {

        LoginPage login = new LoginPage(driver);

        login.emptyFieldLogin();
        Thread.sleep(5000);
    }


    @Test(priority = 3)
    public void logout() throws InterruptedException {

        LoginPage login = new LoginPage(driver);

        login.validLogin(
                dataProp.getProperty("loginEmail"),
                dataProp.getProperty("loginPassword")
        );
        Thread.sleep(5000);

        login.logout();
    }
    
    @Test(priority = 4)
    public void invalidPasswordLogin() throws InterruptedException {

        LoginPage login = new LoginPage(driver);

        login.invalidPasswordLogin(
                dataProp.getProperty("invalidLoginEmail"),
                dataProp.getProperty("invalidLoginPassword")
        );
        Thread.sleep(5000);

    }
    
    @Test(priority = 5)
    public void invalidEmailLogin() throws InterruptedException {

        LoginPage login = new LoginPage(driver);

        login.invalidEmailLogin(
                dataProp.getProperty("invalidEmail"),
                dataProp.getProperty("invalidEmailPassword")
        );
        Thread.sleep(5000);

    }

}