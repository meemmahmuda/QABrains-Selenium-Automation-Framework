package Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.base;
import pages.SignupPage;

public class signupTest extends base {

	// TC-01: Empty Signup

	@Test(priority = 1)
	public void emptySignup() throws InterruptedException {

		SignupPage signup = new SignupPage(driver);

		// Navigate to Registration Page
		signup.clickRegistrationButton();

		// Verify Signup Form
		Assert.assertTrue(signup.isSignupFormDisplayed(), "Signup form is not displayed!");

		// Click Signup without entering any data
		signup.clickSignupButton();

		// Verify Required Messages
		Assert.assertTrue(signup.verifyRequiredMessages(), "Required validation messages are not displayed!");
		Thread.sleep(5000);
	}

	// TC-02: Password Minimum Length

	@Test(priority = 2)
	public void passwordValidation() throws InterruptedException {

		SignupPage signup = new SignupPage(driver);

		// Navigate to Registration Page
		signup.clickRegistrationButton();
		   signup.showPasswords();

		// Enter Signup Information
		signup.enterName(dataProp.getProperty("signupName"));
		signup.selectCountry(dataProp.getProperty("signupCountry"));
		signup.selectAccountType(dataProp.getProperty("signupAccount"));

		signup.enterEmail("short" + System.currentTimeMillis() + "@gmail.com");

		// Enter short password
		signup.enterPassword(dataProp.getProperty("shortPassword"));

		// Confirm Password remains empty

		signup.clickSignupButton();

		// Verify Password Minimum Length
		Assert.assertTrue(signup.verifyPasswordValidation(),
				"Password must be at least 6 characters validation is not displayed!");
		Thread.sleep(5000);
	}

	// TC-03: Password Mismatch

	@Test(priority = 3)
	public void passwordMismatch() throws InterruptedException {

		SignupPage signup = new SignupPage(driver);

		// Navigate to Registration Page
		signup.clickRegistrationButton();
		   signup.showPasswords();

		// Enter Signup Information
		signup.enterName(dataProp.getProperty("signupName"));
		signup.selectCountry(dataProp.getProperty("signupCountry"));
		signup.selectAccountType(dataProp.getProperty("signupAccount"));

		signup.enterEmail("mismatch" + System.currentTimeMillis() + "@gmail.com");

		signup.enterPassword(dataProp.getProperty("validPassword"));

		signup.enterConfirmPassword(dataProp.getProperty("mismatchPassword"));

		signup.clickSignupButton();

		// Verify Password Mismatch
		Assert.assertTrue(signup.verifyPasswordMismatch(), 
				"Password mismatch validation message is not displayed!");
		Thread.sleep(5000);
	}

	// TC-04: Successful Signup

	@Test(priority = 4)
	public void successfulSignup() throws InterruptedException {

		SignupPage signup = new SignupPage(driver);


		// Navigate to Registration Page
		signup.clickRegistrationButton();
		   signup.showPasswords();
		// Enter Signup Information
		signup.enterName(dataProp.getProperty("signupName"));
		signup.selectCountry(dataProp.getProperty("signupCountry"));
		signup.selectAccountType(dataProp.getProperty("signupAccount"));

		// Generate Unique Email
		String email = "mahmuda" + System.currentTimeMillis() + "@gmail.com";

		signup.enterEmail(email);

		signup.enterPassword(dataProp.getProperty("validPassword"));

		signup.enterConfirmPassword(dataProp.getProperty("validPassword"));

		signup.clickSignupButton();

		// Verify Successful Registration
		Assert.assertTrue(signup.verifyRegistrationSuccess(), 
				"Registration success message is not displayed!");
		Thread.sleep(5000);
	}

}