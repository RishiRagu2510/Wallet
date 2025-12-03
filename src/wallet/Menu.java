package wallet;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {

    private final DBCode db;
    private final Scanner sc;
    private final String userName;

    public Menu(DBCode db, Scanner sc, String userName) {
        this.db = db;
        this.sc = sc;
        this.userName = userName;
    }

    public void view() throws SQLException {
        System.out.println("\n\t\tYOUR WALLET DETAILS");

        while (true) {
            System.out.print("DASHBOARD\n0. Exit.\n1. Add Account.\n2. View Your Wallet.\n3. Transaction.\n4. Remove your Account.\n\nEnter Your Choice : "
            );

            int c = sc.nextInt();

            if (c == 1) {
                addAccount();
            } 
            else if (c == 2) {
                DBCode db=new DBCode();
                ArrayList<Account> s=db.view(userName);
                System.out.println("\n\t\t\t\t\t\t\t\tLIST of YOUR ACCOUNTS");
                System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------");
                String row = String.format("%-15s%-15s%-20s%-15s%-15s%-20s%-15s%-20s%-15s","FIRST NAME","LAST NAME","PHONE NUMBER","CITY","BANK NAME","ACCOUNT NUMBER","IFSC CODE","TOTAL BALANCE","CREATED_AT");
                System.out.println("\t" + row);
                System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------");
                for(var x:s) {
                	String output = String.format("%-15s%-15s%-20s%-15s%-15s%-20s%-15s%-20s%-15s",x.getFirstName(),x.getLastName(),x.getPhoneNumber(),x.getCity(),x.getBankName(),x.getAccountNumber(),x.getIfscCode(),x.getTotalBalance(),x.getCreatedAt());
                  System.out.println("\t" + output);
                }
            } 
            else if (c == 3) {
                transactionMenu();
            } 
            else if (c == 4) {
                removeAccount();
            } 
            else if (c == 0) {
                System.out.println("Returning to main menu...");
                break;
            } 
            else {
                System.out.println("Invalid Option");
            }
        }
    }

    private void addAccount() throws SQLException {
        System.out.print("Enter First Name : ");
        sc.nextLine();
        String first_name = sc.nextLine();
        System.out.print("Enter Last Name : ");
        String last_name = sc.nextLine();
        System.out.print("Enter Mobile Number : ");
        String phone_number = sc.nextLine();
        System.out.print("Enter city : ");
        String city = sc.nextLine();
        System.out.print("Enter Bank Name [ONLY KVB, SBI, INDIAN BANK and CANARA BANK]: ");
        String bank_name = sc.nextLine();
        System.out.print("Enter Account Number : ");
        String account_number = sc.nextLine();
        System.out.print("Enter IFSC Code : ");
        String ifsc_code = sc.nextLine();
        int res = db.add(first_name, last_name, phone_number, city, bank_name, account_number, ifsc_code, userName);
        System.out.println(res != 0 ? "Saved" : "Failed");
        System.out.println();
    }

    private void transactionMenu() throws SQLException {
        System.out.print("1. Deposit Amount \n2. Withdraw Amount\n\nEnter your Choice : ");
        int x = sc.nextInt();

        if (x == 1) {
            System.out.print("Enter Your Account Number : ");
            String account_number = sc.next();

            if (!db.getAccNumber(account_number)) {
                System.out.println("Your account number is not there");
            } 
            else {
                System.out.print("Enter Amount to Deposit : ");
                double amount = sc.nextDouble();

                db.deposit(amount, account_number);
                System.out.println("Deposit Successful");
                System.out.println();
            }
        } 
        else if (x == 2) {
            System.out.print("Enter Your Account Number : ");
            String account_number = sc.next();

            if (!db.getAccNumber(account_number)) {
                System.out.println("Your account number is not there");
            } 
            else {
                System.out.print("Enter Amount to withdraw : ");
                double amount = sc.nextDouble();

                double balance = db.getBalance(account_number);

                if (amount > balance) {
                    System.out.println("Your balance is lower than your withdraw amount...");
                    System.out.println("Please Provide less than your Balance " + balance);
                } 
                else {
                    db.withdraw(amount, account_number);
                    System.out.println("Withdraw Successful");
                    System.out.println();
                }
            }
        } else {
            System.out.println("Invalid choice");
        }
    }

    private void removeAccount() throws SQLException {
        System.out.print("Enter your Phone Number : ");
        String phn = sc.next();

        if (!db.getPhoneNumber(phn)) {
            System.out.println("Your Mobile Number is not there...");
        } 
        else {
            System.out.print("Enter Your Account Number : ");
            String acc = sc.next();

            if (!db.getAccNumber(acc)) {
                System.out.println("Your Account Number is not there...");
            } 
            else {
                int res = db.remove(phn, acc);
                System.out.println(res != 0 ? "Deleted" : "Failed");
            }
        }
    }
}
