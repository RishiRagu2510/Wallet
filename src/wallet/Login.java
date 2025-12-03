package wallet;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Login {
	String url = "jdbc:mysql://localhost/wallet";
    String uname = "root";
    String pwd = "root";
    Connection con;
    public boolean login(String u,String pwd) throws SQLException {
    	String q="Select * from login where user_name=? and password=?" ;
    	PreparedStatement ps = con.prepareStatement(q);
    	ps.setString(1,u);
    	ps.setString(2, pwd);
    	ResultSet rs=ps.executeQuery();
    	boolean r=false;
    	while(rs.next()) {
    		r=true;
    	}
    	return r;
    }
}
