import java.io.*;
import java.util.*;

// =====================================
// INTERFACES
// =====================================
interface Discountable {
    double applyDiscount();
}

interface Shippable {
    double shippingCharge();
}

// =====================================
// ABSTRACT CLASS (Abstraction)
// =====================================
abstract class ClothingProduct implements Discountable, Shippable {
    private String id;
    private String name;
    private double price;
    private String gender;

    public ClothingProduct(String id, String name, double price, String gender) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.gender = gender;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getGender() { return gender; }

    public abstract void display();
}

// =====================================
// BOYS SECTION
// =====================================
class BoysClothing extends ClothingProduct {
    public BoysClothing(String id, String name, double price) {
        super(id, name, price, "Boys");
    }

    @Override
    public double applyDiscount() { return getPrice() * 0.90; } // 10% discount

    @Override
    public double shippingCharge() { return 100; }

    @Override
    public void display() {
        System.out.println(getId() + " | " + getName() + " | Rs. " + getPrice() + " | Section: Boys");
    }
}

// =====================================
// GIRLS SECTION
// =====================================
class GirlsClothing extends ClothingProduct {
    public GirlsClothing(String id, String name, double price) {
        super(id, name, price, "Girls");
    }

    @Override
    public double applyDiscount() { return getPrice() * 0.85; } // 15% discount

    @Override
    public double shippingCharge() { return 80; }

    @Override
    public void display() {
        System.out.println(getId() + " | " + getName() + " | Rs. " + getPrice() + " | Section: Girls");
    }
}

// =====================================
// PAYMENT SYSTEM (Polymorphism)
// =====================================
abstract class Payment {
    protected double amount;
    public Payment(double amount) { this.amount = amount; }
    public abstract void pay();
}

class CashOnDelivery extends Payment {
    public CashOnDelivery(double amount) { super(amount); }
    @Override
    public void pay() {
        System.out.println("\nOrder confirmed with Cash on Delivery.");
        System.out.println("Amount to be paid on delivery: Rs. " + amount);
    }
}

class OnlinePayment extends Payment {
    public OnlinePayment(double amount) { super(amount); }
    @Override
    public void pay() {
        System.out.println("\nProcessing Online Payment...");
        System.out.println("Payment of Rs. " + amount + " successful!");
    }
}

// =====================================
// CUSTOM EXCEPTION
// =====================================
class ItemNotFoundException extends Exception {
    public ItemNotFoundException(String message) { super(message); }
}

// =====================================
// SHOPPING CART
// =====================================
class Cart {
    private Map<ClothingProduct, Integer> items = new LinkedHashMap<>();

    public void addItem(ClothingProduct product, int qty) {
        items.put(product, items.getOrDefault(product, 0) + qty);
    }

    public void displayCart() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }
        System.out.println("\n===== Cart Details =====");
        double subtotal = 0;
        for (Map.Entry<ClothingProduct, Integer> entry : items.entrySet()) {
            ClothingProduct p = entry.getKey();
            int qty = entry.getValue();
            double discounted = p.applyDiscount();
            System.out.println(p.getName() + " x " + qty + " = Rs. " + (discounted * qty)
                    + " (after section discount)");
            subtotal += discounted * qty;
        }

        // Check total discount
        double total = subtotal;
        if (subtotal > 20000) {
            System.out.println("Total exceeds Rs. 20,000, applying 10% extra discount...");
            total *= 0.9;
        }

        // Add shipping
        double shipping = 0;
        for (Map.Entry<ClothingProduct, Integer> entry : items.entrySet()) {
            shipping += entry.getKey().shippingCharge();
        }

        System.out.println("Subtotal after section discounts: Rs. " + subtotal);
        System.out.println("Shipping Charges: Rs. " + shipping);
        System.out.println("Final Total (after total discount if any + shipping): Rs. " + (total + shipping));
    }

    public double calculateTotal() {
        double subtotal = 0;
        for (Map.Entry<ClothingProduct, Integer> entry : items.entrySet()) {
            subtotal += entry.getKey().applyDiscount() * entry.getValue();
        }
        if (subtotal > 20000) subtotal *= 0.9; // Total discount
        // Add shipping
        for (Map.Entry<ClothingProduct, Integer> entry : items.entrySet()) {
            subtotal += entry.getKey().shippingCharge();
        }
        return subtotal;
    }

    public Map<ClothingProduct, Integer> getItems() { return items; }
    public void clearCart() { items.clear(); }
}

// =====================================
// MAIN CLASS
// =====================================
public class OnlineShoppingSystem {

    private static Scanner sc = new Scanner(System.in);
    private static List<ClothingProduct> products = new ArrayList<>();
    private static Cart cart = new Cart();

    public static void main(String[] args) {

        initializeProducts();

        boolean exit = false;
        while (!exit) {
            System.out.println("\n===== Online Clothing Store (Rs.) =====");
            System.out.println("1. View Boys Section");
            System.out.println("2. View Girls Section");
            System.out.println("3. Add Items to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Checkout");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = getIntInput();
            switch (choice) {
                case 1 -> displayByGender("Boys");
                case 2 -> displayByGender("Girls");
                case 3 -> addMultipleItemsToCart();
                case 4 -> cart.displayCart();
                case 5 -> checkout();
                case 6 -> exit = true;
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void initializeProducts() {
        // Boys Section
        products.add(new BoysClothing("B1", "Cap", 800));
        products.add(new BoysClothing("B2", "Pant", 2000));
        products.add(new BoysClothing("B3", "T-Shirt", 1200));
        products.add(new BoysClothing("B4", "Hoodie", 2500));
        products.add(new BoysClothing("B5", "Jacket", 3500));
        products.add(new BoysClothing("B6", "Vest", 900));

        // Girls Section
        products.add(new GirlsClothing("G1", "Skirt", 1800));
        products.add(new GirlsClothing("G2", "T-Shirt", 1300));
        products.add(new GirlsClothing("G3", "Jacket", 3200));
        products.add(new GirlsClothing("G4", "Hoodie", 2700));
        products.add(new GirlsClothing("G5", "Pant", 2100));
        products.add(new GirlsClothing("G6", "Trouser", 2400));
    }

    private static void displayByGender(String gender) {
        System.out.println("\n===== " + gender + " Section =====");
        for (ClothingProduct p : products) {
            if (p.getGender().equalsIgnoreCase(gender)) p.display();
        }
    }

    // =======================
    // MULTIPLE ITEM ORDERING
    // =======================
    private static void addMultipleItemsToCart() {
        displayByGender("Boys");
        displayByGender("Girls");

        while (true) {
            System.out.print("\nEnter Product ID to add to cart (or 0 to finish): ");
            String id = sc.next().trim();
            sc.nextLine(); // clear buffer

            if (id.equals("0")) break;

            try {
                ClothingProduct product = findProduct(id);

                System.out.print("Enter Quantity: ");
                int qty = getIntInput();

                if (qty <= 0) throw new IllegalArgumentException("Quantity must be positive!");

                cart.addItem(product, qty);
                System.out.println("Added: " + product.getName() + " x " + qty);

            } catch (ItemNotFoundException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static ClothingProduct findProduct(String id) throws ItemNotFoundException {
        for (ClothingProduct p : products) {
            if (p.getId().equalsIgnoreCase(id)) return p;
        }
        throw new ItemNotFoundException("Product not found!");
    }

    private static void checkout() {
        if (cart.getItems().isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        cart.displayCart();
        double total = cart.calculateTotal();

        System.out.println("\nChoose Payment Method:");
        System.out.println("1. Cash on Delivery");
        System.out.println("2. Online Payment");
        System.out.print("Enter choice: ");

        int choice = getIntInput();
        Payment payment;
        switch (choice) {
            case 1 -> payment = new CashOnDelivery(total);
            case 2 -> payment = new OnlinePayment(total);
            default -> {
                System.out.println("Invalid payment option!");
                return;
            }
        }

        payment.pay();  // Runtime polymorphism
        saveToFile(total);
        System.out.println("Order placed successfully!");
        cart.clearCart();
    }

    private static void saveToFile(double total) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("orders.txt", true))) {
            writer.write("Order Details:\n");
            for (Map.Entry<ClothingProduct, Integer> entry : cart.getItems().entrySet()) {
                writer.write(entry.getKey().getName() + " x " + entry.getValue() + "\n");
            }
            writer.write("Total Paid: Rs. " + total + "\n");
            writer.write("-------------------------\n");
        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }

    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Enter a number: ");
            }
        }
    }
}
