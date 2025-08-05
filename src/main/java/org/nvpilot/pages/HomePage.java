package org.nvpilot.pages;

import lombok.Getter;
import org.apache.logging.log4j.Logger;
import org.nvpilot.constants.BaseConstant;
import org.nvpilot.enums.SortOption;
import org.nvpilot.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.nvpilot.utils.LoggerClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

@Getter
public class HomePage{
    private final WebDriver driver;
    private static final Logger logger = LoggerClass.getLogger(HomePage.class);
    private final By searchProductTextBox              = By.id("twotabsearchtextbox");
    private final By searchProductSubmitButton         = By.id("nav-search-submit-button");
    private final By productBrandNameText              = By.xpath(".//*[@data-cy = 'title-recipe']/a/h2/span");
    private final By lowerPriceSlider                  = By.xpath("//input[contains(@id, 'range-slider_slider-item_lower-bound-slider')]");
    private final By upperPriceSlider                  = By.xpath("//input[contains(@id, 'range-slider_slider-item_upper-bound-slider')]");
    private final By priceProductResultText            = By.xpath("//span[@id = 'price-link']/following-sibling::a//span[@class = 'a-price-whole']");
    private final By goProductRangeSelectButton        = By.xpath(".//input[@aria-label = 'Go - Submit price range']");
    private final By selectSortProductDropdown         = By.id("s-result-sort-select");
    private final String listedProductsSelectLinks     = "(.//*[@data-action='puis-card-container-declarative']//div[@data-cy='title-recipe']//a)[%d]";
    private final String selectBrandNameFilterCheckbox = ".//*[@id='brandsRefinements']//a[contains(@aria-label, 'Apply the filter %s to narrow results')]/div";
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public By getBrandFilterXPath(String brandName) {
        logger.info("Building xpath for {} brand filter",brandName);
        return By.xpath(String.format(selectBrandNameFilterCheckbox, brandName));
    }

    public void navigateAndSearchProduct(String productName)
    {
        logger.info("Search the {} product", productName);
        boolean waitResult = WaitUtils.waitUntilClickable(driver, searchProductSubmitButton, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        driver.findElement(searchProductTextBox).click();
        driver.findElement(searchProductTextBox).sendKeys(productName);
        if(waitResult)
            driver.findElement(searchProductSubmitButton).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public void clickBrandFilterCheckbox(String brandName)
    {
        logger.info("Select the {} brand filter", brandName);
        driver.findElement(getBrandFilterXPath(brandName)).click();
        WaitUtils.waitForPageToLoad(driver);
    }

    public List<String> getAllProductBrandNameSearchResultText() {
        WaitUtils.waitForPresenceOfAllElementsLocated(driver, productBrandNameText, BaseConstant.BASIC_WAIT_TIMEOUT);
        logger.info("Returning list of all product names listed on the search result page");
        List<WebElement> allProductNameElement = driver.findElements(productBrandNameText);
        System.out.println("Total visible products found: " + allProductNameElement.size());
        List<String> allProductName = new ArrayList<>();
        for (WebElement element : allProductNameElement) {
            String brand = element.getText().trim();
            if (!brand.isEmpty()) {
                System.out.println("Brand: " + brand);
                allProductName.add(brand);
            }
        }

        return allProductName;
    }

    public WebElement getLowerPriceSliderElement() {
        return driver.findElement(lowerPriceSlider);
    }

    public WebElement getUpperPriceSliderElement() {
        return driver.findElement(upperPriceSlider);
    }

    public List<WebElement> getAllProductPriceText() {
        return driver.findElements(priceProductResultText);
    }

    public void clickProductRangeSelectButton() {
        logger.info("Click on Go product range button after selecting range");
        driver.findElement(goProductRangeSelectButton).click();
        WaitUtils.waitForPageToLoad(driver);
        WaitUtils.hardWait(driver, BaseConstant.MINOR_WAIT_TIMEOUT);
    }

    public void sortProductsBy(SortOption sortOption) {
        logger.info("Sort product by {}", sortOption.getValue());
        boolean waitResult = WaitUtils.waitUntilClickable(driver, selectSortProductDropdown, BaseConstant.EXTENDED_WAIT_TIMEOUT, BaseConstant.EXTENDED_POLLING);
        if(waitResult) {
            Select selectSortingType = new Select(driver.findElement(selectSortProductDropdown));
            String valueSorting = sortOption.getValue();
            selectSortingType.selectByVisibleText(valueSorting);
        }
        WaitUtils.waitForPageToLoad(driver);
    }

    public void selectNthListedProduct(int nthItem) {
        WebElement selectProduct = driver.findElement(By.xpath(String.format(listedProductsSelectLinks, nthItem)));
        String urlProduct = selectProduct.getAttribute("href");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.open(arguments[0], '_blank');", urlProduct);
        ArrayList<String> tabWindows = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabWindows.get(1));
        WaitUtils.waitForPageToLoad(driver);
    }
}
