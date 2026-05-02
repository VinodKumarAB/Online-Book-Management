package test;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/customerlog")
public class CustomerLogin extends HttpServlet {
	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
CustomerBean cb=new CustomerLoginDAO().login(req.getParameter("uname"),req.getParameter("pword"));
		
		if(cb==null) {
			req.setAttribute("msg","Invlid Login Process..<br>");
			req.getRequestDispatcher("home.jsp").forward(req, res);
			
		}else {
			
			HttpSession hs=req.getSession();
			
			hs.setAttribute("cbean", cb);
			req.getRequestDispatcher("customerlogin.jsp").forward(req, res);
			
		}
	}

}
