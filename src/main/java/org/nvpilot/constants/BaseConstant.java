package org.nvpilot.constants;

public class BaseConstant {
    //URL's & paths amazon.in
    public static final String BASE_URL     = "https://www.amazon.in";
    public static final String DOWNLOAD_DIR = System.getProperty("user.dir") + "/output/downloads";

    // Page Titles to validate in @Test
    public static final String LANDING_PAGE_TITLE = "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in";

    // Product and filter details
    public static final String PRODUCT_NAME   = "Smartwatch";
    public static final int NTH_PRODUCT_NUMBER = 1;
    public static final int LOWER_PRICE_AMOUNT = 1000;
    public static final int UPPER_PRICE_AMOUNT = 5100;
    public static final String PRODUCT_IN_STOCK = "In stock";
    public static final String BUY_PRODUCT_QTY = "1";

    // Timeouts & Random values
    public static final int MINOR_WAIT_TIMEOUT    = 5;
    public static final int BASIC_WAIT_TIMEOUT    = 10;
    public static final int EXTENDED_WAIT_TIMEOUT = 15;
    public static final int LONG_WAIT_TIMEOUT     = 25;
    public static final int BASIC_POLLING         = 2000;
    public static final int EXTENDED_POLLING      = 5000;
    public static final Integer NAME_RANDOM_SIZE         = 3;

}
