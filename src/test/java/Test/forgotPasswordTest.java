package Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.base;
import pages.ForgotPasswordPage;

public class forgotPasswordTest extends base {

    // Test 1: Open Forgot Password Page
    @Test(priority = 1)
    public void openForgotPassword() {

        ForgotPasswordPage forgot = new ForgotPasswordPage(driver);

        forgot.clickForgotPassword();

        Assert.assertTrue(forgot.isForgotPasswordPageDisplayed(),
                "Forgot Password page did not open!");
    }


    // Test 2: Empty Email Validation
    @Test(priority = 2)
    public void emptyEmail() throws InterruptedException {

        ForgotPasswordPage forgot = new ForgotPasswordPage(driver);

        forgot.clickForgotPassword();

        Assert.assertTrue(forgot.isForgotPasswordPageDisplayed());

        forgot.clickResetPassword();

        Assert.assertTrue(forgot.verifyEmailRequiredMessage(),
                "Email required message is not displayed!");
        Thread.sleep(5000);
    }


    // Test 4: Valid Email - Password Reset Success
    @Test(priority = 4)
    public void validEmail() throws InterruptedException {

        ForgotPasswordPage forgot = new ForgotPasswordPage(driver);

        forgot.clickForgotPassword();

        String email = dataProp.getProperty("forgotPasswordEmail");

        forgot.enterEmail(email);

        forgot.clickResetPassword();

        Assert.assertTrue(forgot.verifyPasswordResetSuccess(),
                "Password reset success message is not displayed!");
        Thread.sleep(5000);
    }

}