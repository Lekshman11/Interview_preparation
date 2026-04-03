import java.util.ArrayList;
public class Bill {
    private double totalAmount;
    private ArrayList<BillItem> items;
    public Bill() {
        this.totalAmount = 0;
        this.items = new ArrayList<>();
    }
    public void addItem(BillItem item) {
        this.items.add(item);
    }
    public double calculateTotal() {
        totalAmount = 0;
        for( int i = 0; i < this.items.size(); i++ ) {
            BillItem item = items.get(i);
            totalAmount+=item.getSubtotal();
        }
        return totalAmount;
    }
    public void generateBill() {
        System.out.println("------ BILL ------");
        for(int i = 0; i < items.size(); i++) {
            BillItem item = items.get(i);
            System.out.println(item);
        }
        System.out.println("------------------");
        System.out.println("Total Amount: " + calculateTotal());
    }
}