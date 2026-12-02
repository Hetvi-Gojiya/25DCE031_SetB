package kitchen.model;

// Final utility class that provides menu item prices
public final class Menu {

    // Private constructor prevents creating Menu objects
    private Menu() {
    }

    public static int price(String item) throws ItemUnavailableException {
        if (item == null) {
            throw new ItemUnavailableException("null");
        }

        switch (item) {
            case "Pizza":
                return 300;
            case "Pasta":
                return 250;
            case "Soup":
                return 150;
            default:
                throw new ItemUnavailableException(item);
        }
    }
}
