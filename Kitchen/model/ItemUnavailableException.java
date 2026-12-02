package kitchen.model;

// Checked custom exception thrown when an ordered item is not on the menu
public class ItemUnavailableException extends Exception {

    public ItemUnavailableException(String item) {
        super(item + " is not on the menu");
    }
}
