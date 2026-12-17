class ApplicationConfig {

    static String appName;
    static String version;
    static int maxUsers;

    // Static block
    static {
        appName = "Student Management System";
        version = "1.0";
        maxUsers = 100;

        System.out.println("Application Configuration Loaded");
    }

    static void display() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Users: " + maxUsers);
    }

    static boolean checkVersion(String v) {
        return version.equals(v);
    }

    public static void main(String[] args) {

        System.out.println("\nApplication Details");
        System.out.println("-------------------");

        display();

        System.out.println("\nVersion Checking:");

        if (checkVersion("1.0")) {
            System.out.println("Version Supported");
        } else {
            System.out.println("Version Not Supported");
        }
    }
}