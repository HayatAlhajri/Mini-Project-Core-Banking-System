package miniProject;

public class SavingsAccount extends Account {

    private static final double MIN_BALANCE = 1000;

    public SavingsAccount(int accountNumber, double balance, Customer customer) {

        super(accountNumber, balance, customer);
    }

    @Override

    public void withdraw(double amount) {

        if (amount <= 0) {

            throw new IllegalArgumentException("Invalid Withdrawal Amount");
        }

        if (balance - amount < MIN_BALANCE) {

            throw new IllegalArgumentException("Minimum Balance Must Remain 1000");
        }

        balance -= amount;

    }

    @Override

    public void displayDetails() {

        System.out.println("\nAccount Type : Savings");

        super.displayDetails();

    }

}