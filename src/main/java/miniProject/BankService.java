package miniProject;

import java.io.*;
import java.util.ArrayList;

public class BankService {

    private ArrayList<Customer> customers = new ArrayList<>();
    private ArrayList<Account> accounts = new ArrayList<>();
    private ArrayList<Transaction> transactions = new ArrayList<>();

    
    public void addCustomer(Customer customer) {

        if (findCustomer(customer.getCustomerId()) != null) {
            throw new IllegalArgumentException("Customer ID Already Exists");
        }

        customers.add(customer);
    }

    public Customer findCustomer(int customerId) {

        for (Customer c : customers) {

            if (c.getCustomerId() == customerId) {
                return c;
            }
        }

        return null;
    }

  
    public void addAccount(Account account) {

        if (findAccount(account.getAccountNumber()) != null) {
            throw new IllegalArgumentException("Account Number Already Exists");
        }

        accounts.add(account);
    }

    public Account findAccount(int accountNumber) {

        for (Account account : accounts) {

            if (account.getAccountNumber()
                    == accountNumber) {

                return account;
            }
        }

        return null;
    }

   
    public void deposit(int accountNumber,
                        double amount) {

        Account account =
                findAccount(accountNumber);

        if (account == null) {

            System.out.println("Account Not Found");

            return;
        }

        account.deposit(amount);

        transactions.add(
                new Transaction(transactions.size() + 1, accountNumber, "Deposit", amount));

        System.out.println("Deposit Successful");
    }

    public void withdraw(int accountNumber, double amount) {

        Account account = findAccount(accountNumber);

        if (account == null) {

            System.out.println("Account Not Found");

            return;
        }

        account.withdraw(amount);

        transactions.add(
                new Transaction(transactions.size() + 1, accountNumber, "Withdraw",amount));

        System.out.println("Withdrawal Successful");
    }

   
    public void displayAccount(
            int accountNumber) {

        Account account =
                findAccount(accountNumber);

        if (account == null) {

            System.out.println("Account Not Found");

            return;
        }

        account.displayDetails();
    }

    

    public void generateMiniStatement(
            int accountNumber) {

        try {

            PrintWriter writer =
                    new PrintWriter("statement.csv");

            writer.println("TransactionId,AccountNumber,Type,Amount");

            System.out.println("\n===== MINI STATEMENT =====");

            boolean found = false;

            for (Transaction t : transactions) {

                if (t.getAccountNumber() == accountNumber) {

                    found = true;

                    System.out.println(t.getTransactionId() + " " + t.getTransactionType() + " " + t.getAmount());

                    writer.println(t.getTransactionId() + "," + t.getAccountNumber() + "," + t.getTransactionType() + "," + t.getAmount());
                }
            }

            if (!found) {

                System.out.println("No Transactions Found");
            }

            writer.close();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

 
    public void saveCustomersCSV()
            throws Exception {

        PrintWriter writer =
                new PrintWriter("customers.csv");

        writer.println("CustomerId,Name,Gender,Mobile");

        for (Customer c : customers) {

            writer.println(c);
        }

        writer.close();
    }

 
    public void saveAccountsCSV()
            throws Exception {

        PrintWriter writer =
                new PrintWriter("accounts.csv");

        writer.println("AccountNumber,Type,Balance,CustomerId");

        for (Account a : accounts) {

            String type;

            if (a instanceof SavingsAccount) {

                type = "Savings";

            } else {

                type = "Current";
            }

            writer.println(
                    a.getAccountNumber() + "," + type + "," + a.getBalance() + "," + a.getCustomer().getCustomerId());
        }

        writer.close();
    }

    public void saveTransactionsCSV()
            throws Exception {

        PrintWriter writer =
                new PrintWriter("transactions.csv");

        writer.println("TransactionId,AccountNumber,Type,Amount");

        for (Transaction t : transactions) {

            writer.println(t.getTransactionId() + "," + t.getAccountNumber()+ "," + t.getTransactionType()  + ","   + t.getAmount());
        }

        writer.close();
    }

 
    public void loadCustomersCSV()
            throws Exception {

        customers.clear();

        BufferedReader br = new BufferedReader(new FileReader("customers.csv"));

        String line;

        br.readLine();

        while ((line = br.readLine()) != null) {

            String[] data = line.split(",");

            Customer c = new Customer(Integer.parseInt(data[0]),data[1],data[2],data[3]);

            customers.add(c);
        }

        br.close();
    }


    public void loadAccountsCSV()
            throws Exception {

        accounts.clear();

        BufferedReader br = new BufferedReader(new FileReader("accounts.csv"));

        String line;

        br.readLine();

        while ((line = br.readLine()) != null) {

            String[] data = line.split(",");

            int accNo = Integer.parseInt(data[0]);

            String type =data[1];

            double balance = Double.parseDouble(data[2]);

            int customerId = Integer.parseInt(data[3]);

            Customer customer = findCustomer(customerId);

            if (customer != null) {

                if (type.equalsIgnoreCase("Savings")) {

                    accounts.add(new SavingsAccount(accNo,balance,customer));

                } else {

                    accounts.add(new CurrentAccount(accNo,balance,customer));
                }
            }
        }

        br.close();
    }

   
    public void loadTransactionsCSV()
            throws Exception {

        transactions.clear();

        BufferedReader br = new BufferedReader(new FileReader("transactions.csv"));

        String line;

        br.readLine();

        while ((line = br.readLine()) != null) {

            String[] data = line.split(",");

            transactions.add(new Transaction(Integer.parseInt(data[0]),
                            Integer.parseInt(data[1]),data[2],
                            Double.parseDouble(data[3])));
        }

        br.close();
    }

   

    public void saveAccountsObject()
            throws Exception {

        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("accounts.ser"));

        out.writeObject(accounts);

        out.close();
    }

    @SuppressWarnings("unchecked")
    public void loadAccountsObject()
            throws Exception {

        ObjectInputStream in = new ObjectInputStream(new FileInputStream("accounts.ser"));

        accounts = (ArrayList<Account>)in.readObject();

        in.close();
    }

 
    public double getTotalDeposits() {

        double total = 0;

        for (Account a : accounts) {

            total += a.getBalance();
        }

        return total;
    }

    public int getTotalTransactions() {

        return transactions.size();
    }
}