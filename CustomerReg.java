package test;


import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/registerCustomer")
public class CustomerReg extends HttpServlet {
	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		HttpSession hs=req.getSession();
		  hs.setAttribute("uname",req.getParameter("uname"));
		  hs.setAttribute("pword",req.getParameter("pword"));

		  req.setAttribute("msg","Registration Successful");
		  req.getRequestDispatcher("customerlogin.jsp").forward(req,res);
	}

}
