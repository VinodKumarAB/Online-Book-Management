package test;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteBookDAO {
	public int delete(String bcode) {
		int k=0;
		
		try {
			Connection con=DBConnection.getCon();
			PreparedStatement ps=con.prepareStatement("delete from bookdetails49 where code=? ");
			ps.setString(1, bcode);
			 k=ps.executeUpdate();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return k;
	}

}
