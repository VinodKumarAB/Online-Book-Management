package test;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/view2")
public class ViewCustomerBook extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
HttpSession hs=request.getSession(false);
		
		if(hs==null) {
			request.setAttribute("msg", "Session Expired..<br>");
			request.getRequestDispatcher("home.jsp").forward(request, response);
				
		}
		else{
			ArrayList<BookBean> al=new ViewAllBooksDAO().retrive();
			hs.setAttribute("alist", al);
			request.getRequestDispatcher("viewallbookcustomer.jsp").forward(request, response);
			
			
		}
	}

}
