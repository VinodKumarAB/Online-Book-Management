package test;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/adminlog")
public class AdminLoginServlet extends HttpServlet {
 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		AdminBean ab=new AdminLoginDAO().login(request.getParameter("uname"),request.getParameter("pword"));
		
		if(ab==null) {
			request.setAttribute("msg","Invlid Login Process..<br>");
			request.getRequestDispatcher("home.jsp").forward(request, response);
			
		}else {
			
			HttpSession hs=request.getSession();
			
			hs.setAttribute("abean", ab);
			request.getRequestDispatcher("adminlogin.jsp").forward(request, response);
			
		}
		
			}

}
