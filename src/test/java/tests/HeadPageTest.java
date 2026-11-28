package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BasePage;
import pages.HeadPage;

public class HeadPageTest extends BaseTest {
    @Test
    public void verifyWebdriverText() {

        HeadPage homePage = new HeadPage();

        String actualText = homePage.getWebdriverText();

        Assert.assertEquals(
                actualText,
                "WEBDRIVER",
                "Text is incorrect!"
        );
    }
}
