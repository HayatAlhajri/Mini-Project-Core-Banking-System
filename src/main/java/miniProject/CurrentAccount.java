package miniProject;

public class CurrentAccount extends Account {

    private static final double OVERDRAFT = 5000;

    public CurrentAccount(int accountNumber, double balance, Customer customer) {

        super(accountNumber, balance, customer);

    }

    @Override

    public void withdraw(double amount) {

        if (amount <= 0) {

            throw new IllegalArgumentException("Invalid Withdrawal Amount");
        }

        if (balance + OVERDRAFT < amount) {

            throw new IllegalArgumentException("Overdraft Limit Exceeded");
        }

        balance -= amount;
    }

    @Override

    public void displayDetails() {

        System.out.println("\nAccount Type : Current");

        super.displayDetails();
    }

}