package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;

public class HomePageTest extends BaseTest {
    private  HomePage homePage;
    @BeforeClass
    public  void  setUpHomePgae() {
        // Any setup specific to HomePageTest can be done here
        homePage = new HomePage();
    }
    @Test(description =  "HOME_001 - Verify app launched successfully")
    public  void verifyAppLaunchedSuccessfully() {
        Assert.assertEquals(homePage.getDriver().getCurrentPackage(), "com.wdiodemoapp", "Application package is incorrect");
    }

    @Test(description = "HOME_002 - Verify Home tab displayed")
    public void verifyHomeTabDisplayed() {

        Assert.assertTrue(
                homePage.isHomeTabDisplayed(),
                "Home tab is not displayed"
        );
    }

    @Test(description = "HOME_003 - Verify Web tab displayed")
    public void verifyWebTabDisplayed() {

        Assert.assertTrue(
                homePage.isWebTabDisplayed(),
                "Web tab is not displayed"
        );
    }

    @Test(description = "HOME_004 - Verify Login tab displayed")
    public void verifyLoginTabDisplayed() {

        Assert.assertTrue(
                homePage.isLoginTabDisplayed(),
                "Login tab is not displayed"
        );
    }

    @Test(description = "HOME_005 - Verify Forms tab displayed")
    public void verifyFormsTabDisplayed() {

        Assert.assertTrue(
                homePage.isFormsTabDisplayed(),
                "Forms tab is not displayed"
        );
    }

    @Test(description = "HOME_006 - Verify Swipe tab displayed")
    public void verifySwipeTabDisplayed() {

        Assert.assertTrue(
                homePage.isSwipeTabDisplayed(),
                "Swipe tab is not displayed"
        );
    }

    @Test(description = "HOME_007 - Verify Drag tab displayed")
    public void verifyDragTabDisplayed() {

        Assert.assertTrue(
                homePage.isDragTabDisplayed(),
                "Drag tab is not displayed"
        );
    }


}
