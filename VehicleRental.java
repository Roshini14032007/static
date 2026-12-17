
class VehicleRental {

    String regNo;
    String vehicleType;

    static int vehicleCount = 0;

    // Constructor
    VehicleRental(String regNo, String vehicleType) {
        this.regNo = regNo;
        this.vehicleType = vehicleType;
        vehicleCount++;
    }

    // Display vehicle details
    void display() {
        System.out.println("Registration Number: " + regNo);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println();
    }

    // Static method to compare categories
    static boolean compareCategory(VehicleRental v1, VehicleRental v2) {
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }

    // Static method to display count
    static void displayCount() {
        System.out.println("Total Vehicles: " + vehicleCount);
    }

    public static void main(String[] args) {

        VehicleRental v1 = new VehicleRental("TN01AB1234", "Car");
        VehicleRental v2 = new VehicleRental("TN02CD5678", "Bike");
        VehicleRental v3 = new VehicleRental("TN03EF9012", "Car");
        VehicleRental v4 = new VehicleRental("TN04GH3456", "Bus");

        System.out.println("Vehicle Details:");

        v1.display();
        v2.display();
        v3.display();
        v4.display();

        VehicleRental.displayCount();

        System.out.println("\nCategory Comparison:");

        System.out.println("Vehicle 1 and Vehicle 2: "
                + VehicleRental.compareCategory(v1, v2));

        System.out.println("Vehicle 1 and Vehicle 3: "
                + VehicleRental.compareCategory(v1, v3));
    }
}
