
import java.util.Scanner;

class Product {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] name;
        double[] price;
        int[] quantity;

        System.out.println("===== PRODUCT INVENTORY SYSTEM =====");

        System.out.print("Enter number of products: ");
        int n = sc.nextInt();
        sc.nextLine();

        name = new String[n];
        price = new double[n];
        quantity = new int[n];

        int totalQuantity = 0;
        double totalValue = 0;

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Product " + (i + 1) + " Details");

            System.out.print("Product Name: ");
            name[i] = sc.nextLine();

            System.out.print("Price: ");
            price[i] = sc.nextDouble();

            System.out.print("Quantity: ");
            quantity[i] = sc.nextInt();
            sc.nextLine();

            totalQuantity += quantity[i];
            totalValue += price[i] * quantity[i];
        }

        System.out.println("\n===== PRODUCT DETAILS =====");

        for (int i = 0; i < n; i++) {

            System.out.println("\nProduct Name : " + name[i]);
            System.out.printf("Price        : Rs. %.2f%n", price[i]);
            System.out.println("Quantity     : " + quantity[i]);
            System.out.println("----------------------------");
        }

        System.out.println("Total Stock Quantity : " + totalQuantity);
        System.out.printf("Total Inventory Value: Rs. %.2f%n", totalValue);

        sc.close();
    }
}
