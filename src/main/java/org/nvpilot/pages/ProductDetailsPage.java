package org.nvpilot.pages;

import lombok.Getter;
import org.nvpilot.constants.BaseConstant;
import org.nvpilot.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.nvpilot.utils.LoggerClass;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.support.ui.Select;

@Getter
public class ProductDetailsPage {
    private final WebDriver driver;
    private static final Logger logger = LoggerClass.getLogger(ProductDetailsPage.class);

    private final By productDetailsTitle              = By.id("productTitle");
    private final By productPriceDetails              = By.xpath(".//*[@id = 'corePriceDisplay_desktop_feature_div']//span[@class='a-price-whole']");
    private final By productDetailsAvailability       = By.id("availability");
    private final By productQuantityDropdown          = By.name("quantity");
    private final By productAddToCartButton           = By.id("add-to-cart-button");
    private final By productAddWarrantyDialog         = By.id("attach-warranty");
    private final By productAddWarrantyAttachButton   = By.id("attachSiAddCoverage-announce");
    private final By productAddWarrantySkipButton     = By.id("attachSiNoCoverage");
    private final By productProceedToCheckoutButton   = By.name("proceedToRetailCheckout");

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getProductDetailsTitleText() {
        logger.info("Get text value of selected product on product details page.");
        return driver.findElement(productDetailsTitle).getText();
    }

    public int getProductPriceValue() {
        logger.info("Get the selling price of the selected product");
        return Integer.parseInt(driver.findElement(productPriceDetails).getText().replace(",",""));
    }

    public String getProductAvailabilityDetailsText() {
        logger.info("Get the availability of the product text.");
        return driver.findElement(productDetailsAvailability).getText();
    }

    public void selectProductQuantityFromDropdown(String noOfItems)
    {
        logger.info("Getting the selected quantity of product");
        Select selectQuantity = new Select(driver.findElement(productQuantityDropdown));
        selectQuantity.selectByValue(noOfItems);
    }

    public void addProductToCartButtonClick() {
        logger.info("Click on add the selected product to the cart");
        boolean waitResultAddCart = WaitUtils.waitUntilClickable(driver, productAddToCartButton, BaseConstant.BASIC_WAIT_TIMEOUT, BaseConstant.BASIC_POLLING);
        if(waitResultAddCart)
            driver.findElement(productAddToCartButton).click();
        boolean waitResultWarranty = WaitUtils.isElementVisible(driver, productAddWarrantyDialog, BaseConstant.BASIC_WAIT_TIMEOUT);
        if(waitResultWarranty){
            driver.findElement(productAddWarrantySkipButton).click();
            WaitUtils.waitForPageToLoad(driver);
        }
    }

}
