package miniProject;

import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService service = new BankService();

        int choice;

        do {

            System.out.println("\n CORE BANKING SYSTEM ");
            System.out.println("1. Create Customer");
            System.out.println("2. Create Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Display Account");
            System.out.println("6. Mini Statement");
            System.out.println("7. Save Data");
            System.out.println("8. Load Data");
            System.out.println("9. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Customer ID: ");
                    int customerId = sc.nextInt();

                    if (service.findCustomer(customerId) != null) {
                        System.out.println("Customer ID Already Exists");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Gender: ");
                    String gender = sc.nextLine();

                    System.out.print("Mobile Number: ");
                    String mobile = sc.nextLine();

                    service.addCustomer(
                            new Customer(customerId, name, gender, mobile));

                    System.out.println("Customer Created Successfully");
                    break;

                case 2:

                    System.out.print("Customer ID: ");
                    int cid = sc.nextInt();

                    Customer customer =
                            service.findCustomer(cid);

                    if (customer == null) {
                        System.out.println("Customer Not Found");
                        break;
                    }

                    System.out.print("Account Number: ");
                    int accNo = sc.nextInt();

                    if (service.findAccount(accNo) != null) {
                        System.out.println("Account Number Already Exists");
                        break;
                    }

                    System.out.print("Initial Balance: ");
                    double balance = sc.nextDouble();

                    System.out.println("1. Savings");
                    System.out.println("2. Current");
                    System.out.print("Choose Account Type: ");
                    int type = sc.nextInt();

                    if (type == 1) {

                        if (balance < 1000) {
                            System.out.println(
                                    "Savings Account Requires Minimum Balance of 1000");
                            break;
                        }

                        service.addAccount(
                                new SavingsAccount(accNo, balance, customer));

                    } else {

                        service.addAccount(
                                new CurrentAccount(accNo, balance,customer));
                    }

                    System.out.println("Account Created Successfully");
                    break;

                case 3:

                    try {

                        System.out.print("Account Number: ");
                        int depositAccNo = sc.nextInt();

                        System.out.print("Deposit Amount: ");
                        double depositAmount = sc.nextDouble();

                        service.deposit(depositAccNo,depositAmount);

                    } catch (Exception e) {

                        System.out.println(e.getMessage());
                    }

                    break;

                case 4:

                    try {

                        System.out.print("Account Number: ");
                        int withdrawAccNo = sc.nextInt();

                        System.out.print("Withdrawal Amount: ");
                        double withdrawAmount = sc.nextDouble();

                        service.withdraw(withdrawAccNo,withdrawAmount);

                    } catch (Exception e) {

                        System.out.println(e.getMessage());
                    }

                    break;

                case 5:

                    System.out.print("Account Number: ");
                    service.displayAccount(sc.nextInt());

                    break;

                case 6:

                    System.out.print("Account Number: ");
                    service.generateMiniStatement(sc.nextInt());

                    break;

                case 7:

                    try {

                        service.saveCustomersCSV();
                        service.saveAccountsCSV();
                        service.saveTransactionsCSV();
                        service.saveAccountsObject();

                        System.out.println("Data Saved Successfully");

                    } catch (Exception e) {

                        System.out.println(e.getMessage());
                    }

                    break;

                case 8:

                    try {

                        service.loadCustomersCSV();
                        service.loadAccountsCSV();
                        service.loadTransactionsCSV();

                        System.out.println("Data Loaded Successfully");

                    } catch (Exception e) {

                        System.out.println(e.getMessage());
                    }

                    break;

                case 9:

                    System.out.println("Thank You For Using Core Banking System");
                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (choice != 9);

        sc.close();
    }
}