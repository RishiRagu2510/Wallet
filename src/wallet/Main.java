package wallet;

import java.sql.SQLException;
import java.util.Scanner;

public class Main{

    public static void main(String[] args){

        try{
            DBCode db = new DBCode();
            Register reg = new Register();
            Scanner sc = new Scanner(System.in);

            while (true){
                System.out.println("\n\t\t\tWelcome to PAYZO wallet");
                System.out.println("0. Exit");
                System.out.println("1. Login");
                System.out.println("2. Register");
                System.out.print("Enter Your Choice: ");
                int c = sc.nextInt();
                if(c == 1){
                    System.out.print("Enter Your User Name : ");
                    String uname = sc.next();
                    System.out.print("Enter Your Password : ");
                    String pwd = sc.next();
                    if(!db.userExists(uname)){
                        System.out.println("User doesn't exist\n");
                    } 
                    else if(db.login(uname, pwd)){
                        System.out.println("Login Successful\n");
                        Menu menu = new Menu(db, sc, uname);
                        menu.view();
                    } 
                    else{
                        System.out.println("Wrong password\n");
                    }
                } 
                else if (c == 2){
                    System.out.print("Enter a User Name : ");
                    String uname = sc.next();

                    System.out.print("Enter a Password : ");
                    String pwd = sc.next();

                    boolean ok = reg.register(uname, pwd);
                    if(ok){
                        System.out.println("Registration Successful. You can now login.\n");
                    } 
                    else{
                        System.out.println("Registration Failed.\n");
                    }

                } 
                else if(c == 0) {
                    System.out.println("App Closed");
                    sc.close();
                    break;
                } 
                else{
                    System.out.println("Invalid Choice\n");
                }
            }

        } 
        catch(SQLException e) {
            System.out.println("DB Error : " + e.getMessage());
        }
    }
}
