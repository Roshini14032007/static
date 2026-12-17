class ElectricityBill {

    static double pricePerUnit = 5.50;

    int consumerNumber;
    double units;

    ElectricityBill(int consumerNumber, double units) {
        this.consumerNumber = consumerNumber;
        this.units = units;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + units);
        System.out.println("Bill Amount: Rs." + calculateBill(units));
        System.out.println();
    }

    static double calculateBill(double units) {
        return units * pricePerUnit;
    }

    public static void main(String[] args) {

        ElectricityBill c1 = new ElectricityBill(101, 100);
        ElectricityBill c2 = new ElectricityBill(102, 200);
        ElectricityBill c3 = new ElectricityBill(103, 150);

        System.out.println("Electricity Billing System");
        System.out.println("--------------------------");

        System.out.println("Initial Price Per Unit: Rs." + pricePerUnit);
        c1.display();
        c2.display();
        c3.display();

        pricePerUnit = 6.50;

        System.out.println("Updated Price Per Unit: Rs." + pricePerUnit);
        c1.display();
        c2.display();
        c3.display();
    }
}
