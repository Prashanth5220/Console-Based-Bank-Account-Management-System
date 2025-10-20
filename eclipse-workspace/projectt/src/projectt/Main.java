package projectt;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankService service = new BankService();

        while (true) {
            System.out.println("\n====== Bank Menu ======");
            System.out.println("1. Create New Account");
            System.out.println("2. View All Accounts");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Search Account");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println(" Please enter a valid number.");
                sc.nextLine(); 
                continue;
            }

            long accNo;
            double amount;

            switch (choice) {
                case 1:
                    System.out.print("Enter account number: ");
                    accNo = sc.nextLong();
                    sc.nextLine();
                    System.out.print("Enter account holder name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter opening balance: ");
                    double bal = sc.nextDouble();
                    service.createAccount(accNo, bal, name);
                    break;

                case 2:
                    service.displayAccounts();
                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    accNo = sc.nextLong();
                    System.out.print("Enter deposit amount: ");
                    amount = sc.nextDouble();
                    service.deposit(accNo, amount);
                    break;

                case 4:
                    System.out.print("Enter account number: ");
                    accNo = sc.nextLong();
                    System.out.print("Enter withdrawal amount: ");
                    amount = sc.nextDouble();
                    service.withdraw(accNo, amount);
                    break;

                case 5:
                    System.out.print("Enter account number to search: ");
                    accNo = sc.nextLong();
                    service.searchAccount(accNo);
                    break;

                case 6:
                    System.out.println(" Exiting program. Thank you!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println(" Invalid choice. Try again.");
            }
        }
    }
}
