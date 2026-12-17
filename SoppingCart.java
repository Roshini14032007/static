class ShoppingCart {

    static int totalProducts = 0;

    String customerName;
    int cartProducts;

    ShoppingCart(String customerName) {
        this.customerName = customerName;
        this.cartProducts = 0;
    }

    void addProducts(int n) {
        cartProducts += n;
        totalProducts += n;
    }

    void display() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Products in Cart: " + cartProducts);
        System.out.println();
    }

    public static void main(String[] args) {

        ShoppingCart c1 = new ShoppingCart("Ravi");
        ShoppingCart c2 = new ShoppingCart("Priya");
        ShoppingCart c3 = new ShoppingCart("Kumar");

        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(2);

        System.out.println("Online Shopping Cart Details");
        System.out.println("----------------------------");

        c1.display();
        c2.display();
        c3.display();

        System.out.println("Total Products Added: " + totalProducts);
    }
}
