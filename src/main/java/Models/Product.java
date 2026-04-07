package Models;

/**
 * Represents a product in the system.
 * Stores product name, original price, discount price, and discount rate.
 * Provides methods to retrieve product pricing information.
 */
public class Product {

    /** Product name */
    private String name;

    /** Original price before discount */
    private int originalPrice;

    /** Price after discount */
    private int discountPrice;

    /** Discount rate in percentage */
    private int discountRate;

    /**
     * Constructs a Product with name, original price, discount price, and discount rate.
     *
     * @param name product name
     * @param originalPrice original price of the product
     * @param discountPrice price after discount
     * @param discountRate discount rate as a percentage
     */
    public Product(String name, int originalPrice, int discountPrice, int discountRate) {
        this.name = name;
        this.originalPrice = originalPrice;
        this.discountPrice = discountPrice;
        this.discountRate = discountRate;
    }

    /**
     * Returns the product name.
     *
     * @return product name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the original price of the product.
     *
     * @return original price
     */
    public int getOriginalPrice() {
        return originalPrice;
    }

    /**
     * Calculates and returns the price after applying the discount rate.
     *
     * @return discounted price
     */
    public int getDiscountPrice() {
        return originalPrice * (100 - discountRate) / 100;
    }

    /**
     * Returns the discount rate of the product.
     *
     * @return discount rate as a percentage
     */
    public int getDiscountRate() {
        return discountRate;
    }
}