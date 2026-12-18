import java.util.Scanner;

public class Billing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Customer name: ");
        String name = sc.nextLine();

        System.out.print("Number of items: ");
        int n = sc.nextInt();
        sc.nextLine();

        double total = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Item " + i + " name: ");
            String item = sc.nextLine();
            System.out.print("Price: ");
            double price = sc.nextDouble();
            System.out.print("Quantity: ");
            int qty = sc.nextInt();
            sc.nextLine();

            double amount = price * qty;
            total += amount;
            System.out.println(item + " x " + qty + " = " + amount);
        }

        double gst = total * 0.18;
        System.out.println("\n----- BILL -----");
        System.out.println("Customer: " + name);
        System.out.println("Subtotal: " + total);
        System.out.println("GST (18%): " + gst);
        System.out.println("Grand Total: " + (total + gst));
    }
}