package wallet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DBCode {
    String url = "jdbc:mysql://localhost/wallet";
    String uname = "root";
    String pwd = "root";
    Connection con;

    public DBCode() throws SQLException {
        con = DriverManager.getConnection(url, uname, pwd);
    }

    public boolean userExists(String username) throws SQLException {
        String q = "SELECT * FROM login WHERE user_name = ?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, username);
        ResultSet rs = ps.executeQuery();
        return rs.next();
    }

    public boolean login(String username, String password) throws SQLException {
        String q = "SELECT * FROM login WHERE user_name = ? AND password = ?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, username);
        ps.setString(2, password);
        ResultSet rs = ps.executeQuery();
        return rs.next();
    }

    public int add(String first_name, String last_name, String phone_number,String city, String bank_name, String account_number,String ifsc_code, String user_name) throws SQLException {

        String q = "INSERT INTO account(first_name, last_name, phone_number, city, bank_name, account_number, ifsc_code, user_name) VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, first_name);
        ps.setString(2, last_name);
        ps.setString(3, phone_number);
        ps.setString(4, city);
        ps.setString(5, bank_name);
        ps.setString(6, account_number);
        ps.setString(7, ifsc_code);
        ps.setString(8, user_name);   

        return ps.executeUpdate();
    }

//    public void view(String user_name) throws SQLException {
//        String q = "SELECT * FROM account WHERE user_name = ?";
//        PreparedStatement ps = con.prepareStatement(q);
//        ps.setString(1, user_name);
//        ResultSet rs = ps.executeQuery();
//
//        System.out.println("\n\t\t\t\t\t\t\t\tLIST of YOUR ACCOUNTS");
//        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------");
//        String row = String.format("%-15s%-15s%-20s%-15s%-15s%-20s%-15s%-20s%-15s","FIRST NAME","LAST NAME","PHONE NUMBER","CITY","BANK NAME","ACCOUNT NUMBER","IFSC CODE","TOTAL BALANCE","CREATED_AT");
//        System.out.println("\t" + row);
//        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------------");
//
//        while (rs.next()) {
//            String output = String.format("%-15s%-15s%-20s%-15s%-15s%-20s%-15s%-20s%-15s",rs.getString("first_name"),rs.getString("last_name"),rs.getString("phone_number"),rs.getString("city"),rs.getString("bank_name"),rs.getString("account_number"),rs.getString("ifsc_code"),rs.getDouble("balance")+rs.getDouble("points"),rs.getDate("created_at"));
//            System.out.println("\t" + output);
//        }
//        System.out.println();
//    }
    public ArrayList<Account> view(String user_name) throws SQLException{
    	ArrayList<Account> al=new ArrayList<Account>();
    	String q = "SELECT * FROM account WHERE user_name = ?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, user_name);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
        	Account a=new Account(rs.getString("first_name"),rs.getString("last_name"),rs.getString("phone_number"),rs.getString("city"),rs.getString("bank_name"),rs.getString("account_number"),rs.getString("ifsc_code"),rs.getDouble("balance")+rs.getDouble("points"),rs.getDate("created_at"));
        	al.add(a);
        }
        return al;
         
    }

    public int deposit(double amount, String account_number) throws SQLException {
        String q = "UPDATE account SET balance = balance + ?, points  = balance / 1000 WHERE account_number = ?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setDouble(1, amount);
        ps.setString(2, account_number);
        return ps.executeUpdate();
    }

    public int withdraw(double amount, String account_number) throws SQLException {
        String q = "UPDATE account SET balance = balance - ?, points  = balance / 1000 WHERE account_number = ?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setDouble(1, amount);
        ps.setString(2, account_number);
        return ps.executeUpdate();
    }

    public boolean getAccNumber(String account_number) throws SQLException {
        String q = "SELECT account_number FROM account WHERE account_number = ?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, account_number);
        ResultSet rs = ps.executeQuery();
        return rs.next();
    }

    public double getBalance(String account_number) throws SQLException {
        String q = "SELECT balance FROM account WHERE account_number = ?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, account_number);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getDouble(1);
        } else {
            return -1;
        }
    }

    public double getPoints(String account_number) throws SQLException {
        String q = "SELECT points FROM account WHERE account_number = ?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, account_number);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getDouble(1);
        } 
        else {
            return -1;
        }
    }

    public int remove(String phone_number, String account_number) throws SQLException {
        String q = "DELETE FROM account WHERE phone_number = ? AND account_number = ?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, phone_number);
        ps.setString(2, account_number);
        return ps.executeUpdate();
    }

    public boolean getPhoneNumber(String mobile_number) throws SQLException {
        String q = "SELECT phone_number FROM account WHERE phone_number = ?";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, mobile_number);
        ResultSet rs = ps.executeQuery();
        return rs.next();
    }
}
