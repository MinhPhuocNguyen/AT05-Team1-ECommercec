package Constants;

/**
 * Stores common messages used throughout the application.
 * These messages include validation errors, login prompts, and success messages.
 */
public class Messages {

    /** Message displayed when the address field is empty */
    public static final String ADDRESS_MSG = "Địa chỉ không được để trống";

    /** Message displayed when the password field is empty */
    public static final String PASSWORD_MSG = "Mật khẩu không được để trống";

    /** Message displayed when user must login before placing an order */
    public static final String LOGIN_MSG = "Vui lòng đăng nhập mới có thể đặt hàng";

    /** Message displayed when cart is empty or no products selected */
    public static final String EMPTY_MSG = "Vui lòng chọn sản phẩm";

    /** Message displayed after a successful checkout */
    public static final String SUCCES_MSG = "Cảm cơn bạn";
}