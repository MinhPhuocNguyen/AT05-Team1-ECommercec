package Models;

/**
 * Represents an item in the shopping cart.
 * Stores the product, quantity, and total price for the item.
 */
public class CartItems {

    /** The product associated with this cart item */
    private Product product;

    /** Quantity of the product in the cart */
    private int quantity;

    /** Total price for this cart item */
    private int itemTotal;

    /**
     * Constructs a CartItems object with product, quantity, and total price.
     *
     * @param product the product
     * @param quantity quantity of the product
     */
    public CartItems(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    /**
     * Returns the product associated with this cart item.
     *
     * @return product
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Returns the quantity of the product in the cart.
     *
     * @return quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Calculates the expected total price based on product discount price and quantity.
     *
     * @return expected item total
     */
    public int calculateExpectedItemTotal() {
        return product.getDiscountPrice() * quantity;
    }
}