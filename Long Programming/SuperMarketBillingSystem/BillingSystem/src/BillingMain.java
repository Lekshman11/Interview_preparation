import java.util.ArrayList;
import java.util.Scanner;
public class BillingMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bill bill = new Bill();
        ArrayList<Product> productList = new ArrayList<>();
        productList.add(new Product(101, "Rice", 50));
        productList.add(new Product(102, "Milk", 20));
        productList.add(new Product(103, "Soap", 40));
        while(true) {
            System.out.println("\nAvailable Products:");
            for(Product p : productList)
            {
                System.out.println(p);
            }
            System.out.println("\n1 Add Item");
            System.out.println("2 Generate Bill");
            System.out.println("3 Exit");
            System.out.println("Enter choice:");
            int choice = sc.nextInt();
            switch(choice) {
                case 1:
                    System.out.println("Enter product ID:");
                    int id = sc.nextInt();
                    System.out.println("Enter quantity:");
                    int qty = sc.nextInt();
                    Product selectedProduct = null;
                    for(Product p : productList)
                    {
                        if(p.getProductID() == id)
                        {
                            selectedProduct = p;
                            break;
                        }
                    }
                    if(selectedProduct != null)
                    {
                        bill.addItem(new BillItem(selectedProduct, qty));
                        System.out.println("Item added successfully!");
                    }
                    else
                    {
                        System.out.println("Invalid product ID");
                    }
                    break;
                case 2:
                    bill.generateBill();
                    break;
                case 3:
                    System.exit(0);
            }
        }
    }
}