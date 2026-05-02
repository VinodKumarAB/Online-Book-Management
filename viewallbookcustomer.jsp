<%@ page import="test.*,java.util.*" %>

<%
CustomerBean cb = (CustomerBean) session.getAttribute("cbean");
ArrayList<BookBean> al = (ArrayList<BookBean>) session.getAttribute("alist");

if (cb == null) {
    request.getRequestDispatcher("home.jsp").forward(request, response);
    return;
}
%>

<h3>Welcome <%=cb.getfName()%></h3>

<%
if (al == null || al.isEmpty()) {
    out.println("Books not available");
} else {
    for (BookBean bb : al) {
%>
        <%=bb.getCode()%>
        <%=bb.getName()%>
        <%=bb.getAuthor()%>
        <%=bb.getPrice()%>
        <%=bb.getQty()%>
        <a href="buy?code=<%=bb.getCode()%>">BUY</a>
        <br>
<%
    }
}
%>
<a href="Logout">Logout</a>
