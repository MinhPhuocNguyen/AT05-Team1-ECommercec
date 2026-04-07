package Models;

/**
 * Represents a user in the system.
 * Stores login credentials, personal information, and provides default users for testing.
 */
public class User {

    /** The username for login */
    private String username;

    /** The password for login */
    private String password;

    /** The full name of the user */
    private String name;

    /** The email of the user */
    private String email;

    /** The phone number of the user */
    private String phone;

    /** The address of the user */
    private String address;

    /**
     * Constructs a User with a username and password.
     * Typically used for login purposes.
     *
     * @param username the username for login
     * @param password the password for login
     */
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /**
     * Constructs a User with personal information.
     *
     * @param name the full name of the user
     * @param email the email of the user
     * @param phone the phone number of the user
     * @param address the address of the user
     */
    public User(String name, String email, String phone, String address) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    /**
     * Returns the full name of the user.
     *
     * @return the user's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the email of the user.
     *
     * @return the user's email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Returns the phone number of the user.
     *
     * @return the user's phone number
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Returns the address of the user.
     *
     * @return the user's address
     */
    public String getAddress() {
        return address;
    }

    /**
     * Returns the username of the user.
     *
     * @return the username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Returns the password of the user.
     *
     * @return the password
     */
    public String getPassword() {
        return password;
    }

    /** A default regular user for testing purposes */
    public static final User USER = new User("vyvanviet@gmail.com", "123456");

    /** A default admin user for testing purposes */
    public static final User ADMIN = new User("tranthang212@gmail.com", "123123");
}