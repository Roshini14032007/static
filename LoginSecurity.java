
class LoginSecurity {

    String username;
    int attempts = 0;
    boolean locked = false;

    static int MAX_ATTEMPTS;

    // Static block
    static {
        MAX_ATTEMPTS = 3;
        System.out.println("Security Policy Loaded!");
        System.out.println("Maximum Login Attempts: " + MAX_ATTEMPTS);
        System.out.println();
    }

    // Constructor
    LoginSecurity(String username) {
        this.username = username;
    }

    // Static method to check eligibility
    static boolean checkEligibility(LoginSecurity user) {
        return !user.locked && user.attempts < MAX_ATTEMPTS;
    }

    // Login method
    void login(String password) {

        if (!checkEligibility(this)) {
            System.out.println(username + " Account is Locked!");
            return;
        }

        if (password.equals("1234")) {
            System.out.println(username + " Login Successful!");
            attempts = 0;
        } else {
            attempts++;

            System.out.println(username + " Incorrect Password!");
            System.out.println("Attempts: " + attempts);

            if (attempts >= MAX_ATTEMPTS) {
                locked = true;
                System.out.println(username + " Account Locked!");
            }
        }

        System.out.println();
    }

    public static void main(String[] args) {

        LoginSecurity u1 = new LoginSecurity("Ravi");
        LoginSecurity u2 = new LoginSecurity("Priya");
        LoginSecurity u3 = new LoginSecurity("Arun");

        System.out.println("Login Process:");

        // Successful login
        u1.login("1234");

        // Incorrect password
        u2.login("1111");

        // Account locking
        u3.login("2222");
        u3.login("3333");
        u3.login("4444");

        // Check eligibility
        System.out.println("Login Eligibility:");

        System.out.println("Ravi: " + LoginSecurity.checkEligibility(u1));
        System.out.println("Priya: " + LoginSecurity.checkEligibility(u2));
        System.out.println("Arun: " + LoginSecurity.checkEligibility(u3));
    }
}
