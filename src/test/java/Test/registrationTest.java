package Test;

import java.security.PublicKey;

import org.testng.annotations.Test;

import Base.base;
import pages.RegistrationPage;

public class registrationTest extends base{
	
	@Test (priority = 1)
	public void validRegistrationFlow() {
		RegistrationPage registration = new RegistrationPage(driver);
		
		registration.validRegistrationFlow(dataProp.getProperty("name"), dataProp.getProperty("country"), 
				dataProp.getProperty("account"), dataProp.getProperty("email"), 
				dataProp.getProperty("password"), dataProp.getProperty("confirmPassword"));
	}
	
	
	@Test (priority = 2)
	public void inValidConfirmPasswordRegistrationFlow() {
		RegistrationPage registration = new RegistrationPage(driver);
		
		registration.inValidConfirmPasswordRegistrationFlow(dataProp.getProperty("name"), dataProp.getProperty("country"), 
				dataProp.getProperty("account"), dataProp.getProperty("email"), 
				dataProp.getProperty("password"), dataProp.getProperty("inValidConfirmpassword"));
	}
}
