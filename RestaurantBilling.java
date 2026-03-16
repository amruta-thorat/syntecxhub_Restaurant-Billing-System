import java.util.ArrayList;
import java.util.Scanner;

public class RestaurantBilling {

    // Item Class
    static class Item {

        String name;
        double price;
        int quantity;

        Item(String name, double price, int quantity) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        double getTotal() {
            return price * quantity;
        }
    }

    // Cart Class
    static class Cart {

        ArrayList<Item> items = new ArrayList<>();

        void addItem(Item item) {
            items.add(item);
            System.out.println("Item added to cart.");
        }

        void removeItem(String name) {

            for(int i = 0; i < items.size(); i++) {

                if(items.get(i).name.equalsIgnoreCase(name)) {
                    items.remove(i);
                    System.out.println("Item removed.");
                    return;
                }
            }

            System.out.println("Item not found.");
        }

        void showItems() {

            if(items.isEmpty()) {
                System.out.println("Cart is empty.");
                return;
            }
			double total=0;
            System.out.println("\n------ Current Bill ------");

            for(Item i : items) {
					double itemTotal = i.getTotal();
        			total += itemTotal;
                System.out.println(i.name +
                " | Price: " + i.price +
                " | Qty: " + i.quantity +
                " | Total: " + i.getTotal());
            }
            System.out.println("--------------------------");
    		System.out.println("Total of Products: " + total);

        }

        double calculateTotal() {

            double total = 0;

            for(Item i : items) {
                total += i.getTotal();
            }

            return total;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Cart cart = new Cart();
        int choice;

        do {

            System.out.println("\n--- Restaurant Billing System ---");
            System.out.println("1. Add Item");
            System.out.println("2. Remove Item");
            System.out.println("3. Show Bill");
            System.out.println("4. Generate Final Bill");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:

                    System.out.print("Enter item name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();

                    cart.addItem(new Item(name, price, qty));

                    break;

                case 2:

                    sc.nextLine();
                    System.out.print("Enter item name to remove: ");
                    String removeItem = sc.nextLine();

                    cart.removeItem(removeItem);

                    break;

                case 3:
                    cart.showItems();
                    break;

                case 4:

                    cart.showItems();

                    double subtotal = cart.calculateTotal();
                    double gst = subtotal * 0.05;
                    double finalTotal = subtotal + gst;

                    System.out.println("\nSubtotal: " + subtotal);
                    System.out.println("GST (5%): " + gst);
                    System.out.println("Final Bill: " + finalTotal);

                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while(choice != 5);

    }
}