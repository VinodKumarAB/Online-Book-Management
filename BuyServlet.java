package test;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/buy")
public class BuyServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String code = request.getParameter("code");

        try {
            Connection con = DBConnection.getCon();
            PreparedStatement ps = con.prepareStatement(
                    "select * from bookdetails49 where code=?");

            ps.setString(1, code);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                // ✅ Create Bean
                BookBean bb = new BookBean();

                bb.setCode(rs.getString("code"));
                bb.setName(rs.getString("name"));
                bb.setAuthor(rs.getString("author"));
                bb.setPrice(rs.getFloat("price"));
                bb.setQty(rs.getInt("qty"));

                // ✅ Send Bean to JSP
                request.setAttribute("bbean", bb);

                RequestDispatcher rd =
                        request.getRequestDispatcher("buys.jsp");
                rd.forward(request, response);

            } else {
                response.getWriter().println("No Book Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
	}

}
