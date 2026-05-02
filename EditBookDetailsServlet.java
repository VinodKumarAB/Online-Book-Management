package test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/edit")
public class EditBookDetailsServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession hs=request.getSession(false);
		if(hs==null) {
			request.setAttribute("msg", "Session Expired..<br>");
			request.getRequestDispatcher("home.jsp").forward(request, response);
		}
		else {
			String bCode=request.getParameter("bcode");
			
			 if (bCode == null) {
			        request.setAttribute("msg", "Book code missing");
			        request.getRequestDispatcher("viewbooks.jsp").forward(request, response);
			        return;
			    }
			ArrayList<BookBean> al=(ArrayList<BookBean>)hs.getAttribute("alist");
			BookBean foundBook = null;
		    for (BookBean b : al) {
		        if (b.getCode().equals(bCode)) {
		            foundBook = b;
		            break;
		        }
		    }

		    if (foundBook == null) {
		        request.setAttribute("msg", "Book not found");
		        request.getRequestDispatcher("viewbooks.jsp").forward(request, response);
		        return;
		    }
			request.setAttribute("bbean", foundBook);
			request.getRequestDispatcher("editbookdetails.jsp").forward(request, response);
			
			
		}
	}

}
