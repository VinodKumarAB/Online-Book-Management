package test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ViewBookCode {
	
	public BookBean getBook(String code) {

        BookBean bb = null;

        try (Connection con = DBConnection.getCon();
             PreparedStatement ps =
               con.prepareStatement(
                 "select * from bookdetails49 where code=?")) {

            ps.setString(1, code);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                bb = new BookBean();
                bb.setCode(rs.getString("code"));
                bb.setName(rs.getString("name"));
                bb.setAuthor(rs.getString("author"));
                bb.setPrice(rs.getFloat("price"));
                bb.setQty(rs.getInt("qty"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bb;
	}

}
