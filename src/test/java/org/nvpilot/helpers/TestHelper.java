package org.nvpilot.helpers;

import org.apache.logging.log4j.Logger;
import org.nvpilot.base.BaseClass;
import org.nvpilot.constants.BaseConstant;
import org.nvpilot.enums.SortOption;
import org.nvpilot.pages.CartPage;
import org.nvpilot.pages.HomePage;
import org.nvpilot.pages.ProductDetailsPage;
import org.nvpilot.utils.LoggerClass;
import org.nvpilot.utils.WaitUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class TestHelper extends BaseClass {
    private final WebDriver driver;
    private final HomePage homePage;
    private final CartPage cartPage;
    private final ProductDetailsPage productDetailsPage;
    private static final Logger logger = LoggerClass.getLogger(TestHelper.class);

    public TestHelper(WebDriver driver, HomePage homePage, CartPage cartPage, ProductDetailsPage productDetailsPage) {
        this.driver = driver;
        this.homePage = homePage;
        this.cartPage = cartPage;
        this.productDetailsPage = productDetailsPage;
    }

    public boolean checkIfBrandFilterAppliedSuccessfully(String expectedBrandName)
    {
        List<String> allNamesOfProduct = homePage.getAllProductBrandNameSearchResultText();
        for(String x : allNamesOfProduct) {
            if(!x.contains(expectedBrandName))
                return false;
        }
        return true;
    }

    public void adjustSliderValuesIfNecessary(int amountValueLower, int amountValueUpper) {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        String lowerText = homePage.getLowerPriceSliderElement().getAttribute("aria-valuetext").replace("₹", "").replace(",", "").trim();
        String upperText = homePage.getUpperPriceSliderElement().getAttribute("aria-valuetext").replace("₹", "").replace(",", "").replace("+", "").trim();

        int currentLower = Integer.parseInt(lowerText);
        int currentUpper = Integer.parseInt(upperText);

        System.out.println("Current lower value: ₹" + currentLower + ", upper value: ₹" + currentUpper);

        // Get current slider positions
        int currentLowerIndex = Integer.parseInt(homePage.getLowerPriceSliderElement().getAttribute("aria-valuenow"));
        int currentUpperIndex = Integer.parseInt(homePage.getUpperPriceSliderElement().getAttribute("aria-valuenow"));

        int maxIndex = Integer.parseInt(homePage.getLowerPriceSliderElement().getAttribute("aria-valuemax"));  // should be 84 for both

        //Adjust lower slider if needed
        if (amountValueLower > currentLower) {
            for (int i = currentLowerIndex + 1; i <= maxIndex; i++) {
                js.executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', " +
                        "{ bubbles: true })); arguments[0].dispatchEvent(new Event('change', { bubbles: true }));", homePage.getLowerPriceSliderElement(), String.valueOf(i));
                String newVal = homePage.getLowerPriceSliderElement().getAttribute("aria-valuetext").replace("₹", "").replace(",", "").trim();
                int newAmount = Integer.parseInt(newVal);
                if (newAmount >= amountValueLower) {
                    System.out.println("Lower slider set to: ₹" + newAmount);
                    break;
                }
            }
        }

        //Adjust upper slider if needed
        if (amountValueUpper < currentUpper) {
            for (int i = currentUpperIndex - 1; i >= 0; i--) {
                js.executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input', " +
                        "{ bubbles: true })); arguments[0].dispatchEvent(new Event('change', { bubbles: true }));", homePage.getUpperPriceSliderElement(), String.valueOf(i));
                String newVal = homePage.getUpperPriceSliderElement().getAttribute("aria-valuetext").replace("₹", "").replace(",", "").trim();
                int newAmount = Integer.parseInt(newVal);
                if (newAmount <= amountValueUpper) {
                    System.out.println("Upper slider set to: ₹" + newAmount);
                    break;
                }
            }
        }
        WaitUtils.hardWait(driver, BaseConstant.MINOR_WAIT_TIMEOUT);
    }

    public boolean validateProductFilteredByAmount(int lowerPriceAmount, int upperPriceAmount) {
        List<WebElement> allProductPrice = homePage.getAllProductPriceText();
        for(WebElement x:allProductPrice)
        {
            String tempPriceString = x.getText().replace(",","").trim();
            int tempPrice = Integer.parseInt(tempPriceString);
            if(!(tempPrice >= lowerPriceAmount && tempPrice <= upperPriceAmount))
                return false;
        }
        return true;
    }

    public boolean validateSelectedProductName(String brandName, String productName)
    {
       String productDetails = productDetailsPage.getProductDetailsTitleText();
       return productDetails.contains(brandName) && productDetails.contains(productName);
    }

    public boolean validateProductPriceRange(int maxPriceValue, int minPriceValue)
    {
        int value = productDetailsPage.getProductPriceValue();
        return value <= maxPriceValue && value >= minPriceValue;
    }

    public boolean validateProductAvailability(String availabilityProduct)
    {
        return productDetailsPage.getProductAvailabilityDetailsText().equalsIgnoreCase(availabilityProduct);
    }
}
