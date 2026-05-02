package test;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/finalbuy")
public class BuyBook extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		 String code = request.getParameter("code");
	        int reqQty = Integer.parseInt(request.getParameter("reqQty"));

	        try {
	            Connection con = DBConnection.getCon();

	            PreparedStatement ps1 = con.prepareStatement(
	                    "select price, qty from bookdetails49 where code=?");
	            ps1.setString(1, code);
	            ResultSet rs = ps1.executeQuery();

	            if (rs.next()) {

	                float price = rs.getFloat("price");
	                int availableQty = rs.getInt("qty");

	                if (availableQty >= reqQty) {

	                    int newQty = availableQty - reqQty;

	                    PreparedStatement ps2 = con.prepareStatement(
	                            "update bookdetails49 set qty=? where code=?");
	                    ps2.setInt(1, newQty);
	                    ps2.setString(2, code);
	                    ps2.executeUpdate();

	                    float total = price * reqQty;

	                    response.getWriter().println("Book Purchased Successfully");
	                    response.getWriter().println("Total Amount Paid: " + total);
	                } else {
	                    response.getWriter().println("Insufficient Stock");
	                }
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	}

}
