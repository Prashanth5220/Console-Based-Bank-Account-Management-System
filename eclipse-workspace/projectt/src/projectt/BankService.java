package projectt;

import java.util.ArrayList;

public class BankService {
    private ArrayList<BankAccount> accounts = new ArrayList<>();

    public void createAccount(long accountNumber, double balance, String accountHolder) {
        BankAccount acc = new BankAccount(balance, accountNumber, accountHolder);
        accounts.add(acc);
        System.out.println(" Account created successfully");
    }

    public void displayAccounts() {
        if (accounts.isEmpty()) {
            System.out.println(" No accounts found");
        } else {
            for (BankAccount acc : accounts) {
                System.out.println("---------------");
                System.out.println(acc);
            }
        }
    }

    public void deposit(long accountNumber, double amount) {
        BankAccount acc = findAccount(accountNumber);
        if (acc != null) {
            acc.deposit(amount);
            System.out.println(" Amount deposited");
        } else {
            System.out.println(" Account not found");
        }
    }

    public void withdraw(long accountNumber, double amount) {
        BankAccount acc = findAccount(accountNumber);
        if (acc != null) {
            if (acc.withdraw(amount)) {
                System.out.println(" Amount withdrawn");
            } else {
                System.out.println(" Insufficient balance");
            }
        } else {
            System.out.println(" Account not found");
        }
    }

    public void searchAccount(long accountNumber) {
        BankAccount acc = findAccount(accountNumber);
        if (acc != null) {
            System.out.println(" Account found:");
            System.out.println(acc);
        } else {
            System.out.println(" Account not found");
        }
    }

    private BankAccount findAccount(long accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accountNumber) {
                return acc;
            }
        }
        return null;
    }
}
