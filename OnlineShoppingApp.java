package project;
import java.util.Scanner;
public class OnlineShoppingApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Shop shop = new Shop();
        User user = new User("Kankshi");
        boolean shopping = true;
        System.out.println("\nWelcome, " + user.getName() + "!");
        while (shopping) {
            shop.displayProducts();
            System.out.println("\n1. Add to Cart");
            System.out.println("2. Remove from Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter product ID to add: ");
                    String productId = scanner.nextLine();
                    Product p = shop.findProductById(productId);

                    if (p != null) {
                        System.out.print("Enter quantity to add: ");
                        int quantity = scanner.nextInt();
                        scanner.nextLine(); // consume newline
                        user.getCart().addProduct(p, quantity);
                    } else {
                        System.out.println("Product not found!");
                    }
                    break;

                case 2:
                    System.out.print("Enter product ID to remove: ");
                    String removeId = scanner.nextLine();
                    System.out.print("Enter quantity to remove: ");
                    int removeQty = scanner.nextInt();
                    scanner.nextLine();
                    user.getCart().removeProduct(removeId, removeQty);
                    break;

                case 3:
                    user.getCart().displayCart();
                    break;

                case 4:
                    double cost = user.getCart().calculateTotalCost();
                    System.out.println("Total Amount to be Paid: $" + cost);
                    System.out.println("Thank you for shopping with us!");
                    shopping = false;
                    break;

                case 5:
                    System.out.println("Exiting the app. Goodbye!");
                    shopping = false;
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }

        scanner.close();
    }
}
