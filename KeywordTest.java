
package org.dr704.tests;

import org.dr704.utils.KeywordReader;
import org.testng.annotations.Test;

public class KeywordTest extends BaseTest {

    @Test
    public void executeKeywordDrivenTest()
            throws Exception {

        Keyword engine =
                new Keyword(driver);

        String[][] data =
                KeywordReader.readKeywords();

        for (String[] row : data) {

            String stepId = row[0];

            String keyword = row[1];

            String testData = row[2];

            System.out.println(
                    "Executing Step: " + stepId);

            engine.executeKeyword(
                    keyword, testData);
        }

        System.out.println(
                "Keyword Driven Test PASSED");
    }
}
