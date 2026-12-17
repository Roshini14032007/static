class BankAccount {

    static double interestRate = 6.0;

    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: Rs." + balance);
        System.out.println("Interest: Rs." + calculateInterest(balance));
        System.out.println();
    }

    static double calculateInterest(double balance) {
        return balance * interestRate / 100;
    }

    public static void main(String[] args) {

        BankAccount a1 = new BankAccount(1001, 10000);
        BankAccount a2 = new BankAccount(1002, 20000);

        System.out.println("Bank Account Details");
        System.out.println("--------------------");

        System.out.println("Initial Interest Rate: " + interestRate + "%");

        a1.display();
        a2.display();

        interestRate = 8.0;

        System.out.println("Updated Interest Rate: " + interestRate + "%");

        a1.display();
        a2.display();
    }
}