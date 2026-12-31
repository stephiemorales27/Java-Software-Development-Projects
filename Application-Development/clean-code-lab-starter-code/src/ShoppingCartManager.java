import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// TODO 21: Add a class-level Javadoc comment elaborating on the purpose of the ShoppingCartManager class
/**
 * The ShoppingCartManager class provides functionality to manage a shopping cart,
 * including adding, removing, and displaying items.
 */
public class ShoppingCartManager {

    // TODO 1: Refactor and rename cart to cartItems
    private final List<Map<String, Object>> cartItems;

    // TODO 2: Refactor and rename total to totalAmount
    private int totalAmount;

    public ShoppingCartManager() {
        this.cartItems = new ArrayList<>();
        this.totalAmount = 0;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    //TODO 22: Add a method-level Javadoc comment for the addItem method
    /**
     * Adds an item to the shopping cart and updates the total amount.
     *
     * @param itemName the name of the item to add
     * @param price    the price of the item
     */
    public void addItem(String itemName, int price) {

        // TODO 3: Refactor and rename itemDetails to itemDetails
        // TODO 9: Replace the HashMap creation with a call to the createItem method
        Map<String, Object> itemDetails = new HashMap<>();
        
        // TODO 10: Comment out the following two lines adding the item name and price to the HashMap
        itemDetails.put("itemName", itemName);
        itemDetails.put("price", price);

        // Add the item to the cart
        cartItems.add(itemDetails);

        // Add the price to the total   
        totalAmount += price;
    }

    // TODO 23: Add a method-level Javadoc comment for the removeItem method
    /**
     * Removes an item from the shopping cart by name.
     * @param item the name of the item to be removed
     */
    public void removeItem(String item) {

        // TODO 16: Comment out the enhanced for loop
        for (Map<String, Object> cartItem : cartItems) {
            // If the item is found
            if (cartItem.get("itemName").equals(item)) {
                // Subtract the price from the total
                totalAmount -= (int) cartItem.get("price");
                // Remove the item from the cart
                cartItems.remove(cartItem);
                // Exit the loop
                break;
            }
        }

        // TODO 17: Call the findItemByName method with the item name as an argument, and store the result in a variable named itemToRemove
        Map<String, Object> itemToRemove = findItemByName(item);

        // TODO 18: Check if the itemToRemove is not null
        if (itemToRemove != null) {
            // Inside the if block
            // TODO 19: Subtract the price from the totalAmount
            totalAmount -= (int) itemToRemove.get("price");

            // TODO 20: Remove the itemToRemove from the cartItems list
            cartItems.remove(itemToRemove);
        }
    }

    // TODO 24: Add a method-level Javadoc comment for the displayCart method
    /**
     * Displays the items in the shopping cart along with the total amount.
     */
    // TODO 4: Refactor and rename printCart to displayCart
    public void displayCart() {
        System.out.println("Items in cart:");
        // Iterate through the cart
        for (Map<String, Object> cartItem : cartItems) {
            // Print the item name and price
            System.out.println(cartItem.get("itemName") + " - $" + cartItem.get("price"));
        }
        // Print the total
        System.out.println("Total: $" + totalAmount);
    }

    // TODO 25: Add a method-level Javadoc comment for the createItem method

    /**
     * Creates a new item with the given name and price.
     * @param name the name of the item
     * @param price the price of the item
     * @return a Map representing the item
     */

    // TODO 5: Define a private method named createItem with two arguments:
    //  a. name (type String): representing the item name
    //  b. price (type int): representing the item price
    //  c. The return type of the method must be Map<String, Object>

    private Map<String, Object> createItem(String name, int price) {

        // Inside the createItem method
        // TODO 6: Create a new HashMap<String, Object> named newItem to represent the newly created item
        Map<String, Object> newItem = new HashMap<>();

        // TODO 7: Add the item name and price to the newItem HashMap with “itemName” and “price” as keys, using the put method
        newItem.put("itemName", name);
        newItem.put("price", price);

        // TODO 8: Return the newItem HashMap
        return newItem;

    }
    // TODO 26: Add a method-level Javadoc comment for the findItemByName method

    /**
     * Finds an item in the cartItems list by name.
     * @param name the name of the item to find
     * @return the item map if found, null otherwise
     */

    // TODO 11: Define a private method named findItemByName with one argument:
    //  a. name (type String): representing the item name
    //  b. The return type of the method must be Map<String, Object>

    private Map<String,Object> findItemByName(String name) {

        // Inside the findItemByName method
        // TODO 12: Iterate through the cartItems list using the enhanced for loop
        for (Map<String, Object> item : cartItems) {

            // Inside the enhanced for loop
            // TODO 13: Check if the item name matches the given name
            if (item.get("itemName").equals(name)) {

                // Inside the if block
                // TODO 14: Return the item map if the name matches
                return item;
            }
        }
                // TODO 15: Return null if the item is not found
                return null;
            }
        }
