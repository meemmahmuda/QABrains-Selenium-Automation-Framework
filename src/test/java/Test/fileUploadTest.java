package Test;

import org.testng.annotations.Test;

import Base.base;
import pages.formSubmissionPage;

@Test
public class fileUploadTest extends base{
	@Test
	public void fileUpload() throws InterruptedException {
		formSubmissionPage submission = new formSubmissionPage(driver);
		submission.fileUpload();
		Thread.sleep(5000);
	}
}
