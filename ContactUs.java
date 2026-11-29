
package org.dr704.tests;

import java.io.File;

import org.dr704.pages.ContactUsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactUs extends BaseTest {

    @Test
    public void verifyContactUsForm() {

        ContactUsPage contact = new ContactUsPage(driver);

        contact.openContactUsPage();

        contact.fillContactForm(
                "Test User",
                "test@example.com",
                "Automation Testing",
                "This is a sample automation test."
        );

        // Get absolute file path
        String filePath = new File(
                "src/test/resources/testdata/sample.txt"
        ).getAbsolutePath();

        // Upload file
        contact.uploadSampleFile(filePath);

        // Submit form
        contact.submitForm();

        // Accept browser alert
        contact.acceptAlert();

        // Verify success message
        String actualMessage = contact.getSuccessMessage();

        Assert.assertEquals(
                actualMessage,
                "Success! Your details have been submitted successfully.",
                "Contact form submission failed!"
        );

        System.out.println("T03 - Contact Us Test PASSED");
    }
}
