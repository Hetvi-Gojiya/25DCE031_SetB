package kitchen.model;

// Online billing counter with Rs. 40 delivery charge per item
public class OnlineCounter extends Counter {

    public OnlineCounter(String[] items, DaySales sales) {
        super("Online", items, sales);
    }

    @Override
    public int extraCharge() {
        return 40;
    }
}
