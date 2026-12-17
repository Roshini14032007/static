
class ProductInventory {

    int productId;
    String productName;
    double price;

    static double tax = 18.0;

    // Static block
    static {
        tax = 18.0;
        System.out.println("Inventory Management System Loaded!");
        System.out.println("Initial Tax: " + tax + "%");
        System.out.println();
    }

    // Constructor
    ProductInventory(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    // Display product details
    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Final Price: " + calculateFinalPrice(price));
        System.out.println();
    }

    // Static method to calculate final price
    static double calculateFinalPrice(double price) {
        return price + (price * tax / 100);
    }

    // Static method to change tax
    static void changeTax(double newTax) {
        tax = newTax;
    }

    public static void main(String[] args) {

        ProductInventory p1 = new ProductInventory(101, "Laptop", 50000);
        ProductInventory p2 = new ProductInventory(102, "Mobile", 20000);
        ProductInventory p3 = new ProductInventory(103, "Tablet", 15000);

        System.out.println("Products Before Tax Revision:");

        p1.display();
        p2.display();
        p3.display();

        // Change tax percentage
        ProductInventory.changeTax(12.0);

        System.out.println("Products After Tax Revision:");
        System.out.println("Updated Tax: " + tax + "%");
        System.out.println();

        p1.display();
        p2.display();
        p3.display();

        // Calculate without creating an object
        System.out.println("Final Price Without Object: "
                + ProductInventory.calculateFinalPrice(10000));
    }
}
