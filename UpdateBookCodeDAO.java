package test;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateBookCodeDAO {
	public int updateQty(String code, int newQty) {

        int k = 0;

        try (Connection con = DBConnection.getCon();
             PreparedStatement ps =
               con.prepareStatement(
                 "update bookdetails49 set qty=? where code=?")) {

            ps.setInt(1, newQty);
            ps.setString(2, code);

            k = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return k;
	}

}
