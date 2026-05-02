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


@WebServlet("/delete")
public class DeleteBookServlet extends HttpServlet {
	//private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession hs = request.getSession(false);
        if (hs == null) {
            request.getRequestDispatcher("home.jsp").forward(request, response);
            return;
        }

        String bcode = request.getParameter("bcode");

        // 🔴 DELETE FROM DATABASE (IMPORTANT)
        new DeleteBookDAO().delete(bcode);

        // 🔴 DELETE FROM SESSION LIST
        ArrayList<BookBean> al =
                (ArrayList<BookBean>) hs.getAttribute("alist");

        Iterator<BookBean> it = al.iterator();
        while (it.hasNext()) {
            BookBean bb = it.next();
            if (bb.getCode().equals(bcode)) {
                it.remove();
                break;
            }
        }

        request.getRequestDispatcher("viewbooks.jsp").forward(request, response);
	}

}
