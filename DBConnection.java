package test;


import static test.DBInfo.*;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	
private static Connection con=null;
private DBConnection() {}
static {	
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection(dburl,uname,pas);
	}catch(Exception e) {
		
	}

}
public static Connection getCon() {
	return con;
}

}
