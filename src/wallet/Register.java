package wallet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Register {
    String url = "jdbc:mysql://localhost/wallet";
    String uname = "root";
    String pwd = "root";
    Connection con;

    public Register() throws SQLException {
        con = DriverManager.getConnection(url, uname, pwd);
    }

    public boolean register(String u, String p) throws SQLException {
        String q = "INSERT INTO login(user_name, password) VALUES(?, ?)";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, u);
        ps.setString(2, p);
        int rows = ps.executeUpdate(); 
        return rows > 0;    
    }
}
