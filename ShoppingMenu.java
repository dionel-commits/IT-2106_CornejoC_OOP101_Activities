import java.util.Scanner;

public class ShoppingMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int choice;
        double price = 0;
        String itemName = "";

        do {
            System.out.println("\n===== PRODUCT MENU =====");
            System.out.println("1. Burger - $80.00");
            System.out.println("2. Pizza  - $120.00");
            System.out.println("3. Pasta  - $100.00");
            System.out.println("4. Sandwich - $70.00");
            System.out.println("5. Milktea - $90.00");
            System.out.print("Choose an item: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    itemName = "Burger";
                    price = 80.00;
                    break;

                case 2:
                    itemName = "Pizza";
                    price = 120.00;
                    break;

                case 3:
                    itemName = "Pasta";
                    price = 100.00;
                    break;

                case 4:
                    itemName = "Sandwich";
                    price = 70.00;
                    break;

                 case 5:
                    itemName = "Milktea";
                    price = 90.00;
                    break;

                default:
                    System.out.println("Invalid choice.");
                    continue;
            }

            if (choice == 5) {
                break;
            }

            System.out.print("Enter quantity: ");
            int quantity = scanner.nextInt();

            System.out.print("Enter discount percentage: ");
            double discountPercent = scanner.nextDouble();

            double subtotal = price * quantity;
            double discountAmount = subtotal * discountPercent / 100;
            double finalTotal = subtotal - discountAmount;

            System.out.println("\n===== RECEIPT =====");
            System.out.println("Item: " + itemName);
            System.out.println("Price: $" + price);
            System.out.println("Quantity: " + quantity);
            System.out.println("Subtotal: $" + subtotal);
            System.out.println("Discount: $" + discountAmount);
            System.out.println("Final Total: $" + finalTotal);

        } while (choice != 5);

        scanner.close();
    }
}
