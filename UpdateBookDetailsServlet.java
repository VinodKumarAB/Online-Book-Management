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

@WebServlet("/update")
public class UpdateBookDetailsServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		HttpSession hs = request.getSession(false);

        if (hs == null) {
            request.setAttribute("msg", "Session Expired");
            request.getRequestDispatcher("home.jsp").forward(request, response);
            return;
        }

        String bCode = request.getParameter("bcode");
        ArrayList<BookBean> al = (ArrayList<BookBean>) hs.getAttribute("alist");

        BookBean bb = null;
        Iterator<BookBean> it = al.iterator();

        while (it.hasNext()) {
            bb = it.next();

            // 🔴 FIX #1 (reverse equals)
            if (bb.getCode().equals(bCode)) {
                break;
            }
        }

        // 🔴 FIX #2 (stop if book not found)
        if (bb == null) {
            request.setAttribute("msg", "Book not found");
            request.getRequestDispatcher("viewbooks.jsp").forward(request, response);
            return;
        }

        // 🔴 FIX #3 (safe parsing)
        bb.setPrice(Float.parseFloat(request.getParameter("bprice")));
        bb.setQty(Integer.parseInt(request.getParameter("bqty")));

        int k = new UpdateBookDetailDAO().update(bb);

        if (k > 0) {
            request.setAttribute("msg", "Book Updated Successfully");
            request.getRequestDispatcher("viewbooks.jsp").forward(request, response);
        }
	
	}

}
