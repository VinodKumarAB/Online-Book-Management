package test;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/add")
public class AddBookDetailsServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession hs=request.getSession(false);
		
		if(hs==null) {
			request.setAttribute("msg", "Session Expired..<br>");
			request.getRequestDispatcher("home.jsp").forward(request, response);
			
			
		}
		else {
			BookBean bb=new BookBean();
			bb.setCode(request.getParameter("code"));
			bb.setName(request.getParameter("name"));
			bb.setAuthor(request.getParameter("author"));
			bb.setPrice(Float.parseFloat(request.getParameter("price")));
			bb.setQty(Integer.parseInt(request.getParameter("qty")));
			int k=new AddBookDetailSDAO().insert(bb);
			if(k>0) {
				request.setAttribute("msg", "Book details added succesfully..<br>");
			}
			request.getRequestDispatcher("addbookdetails.jsp").forward(request, response);
		}
	}

}
