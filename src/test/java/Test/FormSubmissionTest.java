package Test;

import java.io.IOException;

import org.testng.annotations.Test;

import Base.base;
import pages.Form_SubmissionPage;

public class FormSubmissionTest extends base {

    @Test(priority = 1)
    public void emptyFieldSubmit() throws InterruptedException {

        Form_SubmissionPage form = new Form_SubmissionPage(driver);

        form.openFormSubmission();
        form.emptyFieldSubmit();
        Thread.sleep(5000);
    }
    
    @Test(priority = 2)
    public void validSubmit() throws IOException {

        Form_SubmissionPage form = new Form_SubmissionPage(driver);

        form.openFormSubmission();
        form.validSubmit();
    }
}