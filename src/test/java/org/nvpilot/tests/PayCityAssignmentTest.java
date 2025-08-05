package org.nvpilot.tests;

import org.apache.logging.log4j.Logger;
import org.nvpilot.base.BaseClass;
import org.nvpilot.constants.BaseConstant;
import org.nvpilot.enums.SortOption;
import org.nvpilot.helpers.AssertLogger;
import org.nvpilot.utils.LoggerClass;
import org.nvpilot.utils.WaitUtils;
import org.testng.annotations.*;

@Parameters({"browser"})
public class PayCityAssignmentTest extends BaseClass {

    private static final Logger logger = LoggerClass.getLogger(PayCityAssignmentTest.class);

    @BeforeClass
    public void setUpTest(@Optional("chrome") String browser) {
        setUp(browser);
        logger.info("Current log path: {}", System.getProperty("dynamic.log.name"));
        logger.info("Starting paylocity assignment UI test");
    }

    @Test
    public void searchAnItemTest() {
        logger.debug("Assert that landing Page is loaded successfully?!");
        AssertLogger.assertTrue(logger, WaitUtils.waitForTitle(driver, BaseConstant.LANDING_PAGE_TITLE, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING), "Login Page not loaded successfully!");
        logger.info("Search for smartwatches");
        homePage.navigateAndSearchProduct(BaseConstant.PRODUCT_NAME);
    }

  @Test(dataProvider = "brandProvider", dependsOnMethods = "searchAnItemTest")
  public void filterBrandAndAddToCartTest(String brandOfProduct) {
        logger.info("Set the price lower range and upper range");
        testHelper.adjustSliderValuesIfNecessary(BaseConstant.LOWER_PRICE_AMOUNT, BaseConstant.UPPER_PRICE_AMOUNT);
        homePage.clickProductRangeSelectButton();
        logger.info("Filter brand name");
        homePage.clickBrandFilterCheckbox(brandOfProduct);
        logger.debug("Validate if the search was successful and filter was applied to product Name {}",brandOfProduct);
        AssertLogger.assertTrue(logger, testHelper.checkIfBrandFilterAppliedSuccessfully(brandOfProduct),"Brand filter applied not successful");
        logger.debug("Validate if the amount was applied correct");
        AssertLogger.assertTrue(logger, testHelper.validateProductFilteredByAmount(BaseConstant.LOWER_PRICE_AMOUNT, BaseConstant.UPPER_PRICE_AMOUNT), "Product price is incorrect");
        logger.info("Sort the product list by {}", SortOption.PRICE_HIGH_TO_LOW);
        homePage.sortProductsBy(SortOption.PRICE_HIGH_TO_LOW);
        logger.info("Select the product n = {}",BaseConstant.NTH_PRODUCT_NUMBER);
        homePage.selectNthListedProduct(BaseConstant.NTH_PRODUCT_NUMBER);
        logger.debug("Check if selected product has correct details");
        AssertLogger.assertTrue(logger, testHelper.validateSelectedProductName(brandOfProduct, BaseConstant.PRODUCT_NAME),"Product selected has incorrect data");
        logger.debug("Check if selected product has right price value");
        AssertLogger.assertTrue(logger, testHelper.validateProductPriceRange(BaseConstant.UPPER_PRICE_AMOUNT, BaseConstant.LOWER_PRICE_AMOUNT),"Product selected price is beyond range");
        logger.debug("Check if product is available");
        AssertLogger.assertTrue(logger, testHelper.validateProductAvailability(BaseConstant.PRODUCT_IN_STOCK), "Product is not available");
        logger.info("Adding the product to the cart");
        productDetailsPage.addProductToCartButtonClick();
        logger.debug("Check if the items were added successfully to the cart");
        logger.info("Close the tab and navigate to main window");
  }

    @DataProvider
    public Object[][] brandProvider() {
        return new Object[][] {
                {"Noise"},
                {"Fastrack"},
                {"Titan"},
                {"Boult"}
        };
    }

    @AfterClass(alwaysRun = true)
    public void closeTest() {
        tearDown();
    }
}
