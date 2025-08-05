package org.nvpilot.enums;

public enum SortOption {
    FEATURED("Featured"),
    PRICE_LOW_TO_HIGH("Price: Low to High"),
    PRICE_HIGH_TO_LOW("Price: High to Low"),
    AVERAGE_REVIEW("Avg. Customer Review"),
    NEWEST_ARRIVALS("Newest Arrivals"),
    CUSTOMER_REVIEW("review-rank");

    private final String value;

    SortOption(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
