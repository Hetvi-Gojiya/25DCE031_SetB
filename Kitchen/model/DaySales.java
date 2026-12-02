package kitchen.model;

public class DaySales {

    private int billCount;
    private int total;

    // Synchronized 
    public synchronized int issueBill(int amount) {
        billCount++;
        total = total + amount;
        return billCount;
    }

    public synchronized int getBillCount() {
        return billCount;
    }

    public synchronized int getTotal() {
        return total;
    }
}
