<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="java.util.*, test.*" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Books</title>
</head>
<body>

<%
    AdminBean ab = (AdminBean) session.getAttribute("abean");
    ArrayList<BookBean> al = (ArrayList<BookBean>) session.getAttribute("alist");

    if (ab == null) {
        response.sendRedirect("home.jsp");
        return;
    }

    out.println("<h3>Welcome Admin: " + ab.getfName() + "</h3>");
%>

<h2>Book Details</h2>

<%
    if (al == null || al.size() == 0) {
        out.println("<p>No books available</p>");
    } else {
%>

<table border="1" cellpadding="10">
    <tr>
        <th>Code</th>
        <th>Name</th>
        <th>Author</th>
        <th>Price</th>
        <th>Qty</th>
        <th>Action</th>
    </tr>

<%
        for (BookBean bb : al) {
%>
    <tr>
        <td><%= bb.getCode() %></td>
        <td><%= bb.getName() %></td>
        <td><%= bb.getAuthor() %></td>
        <td><%= bb.getPrice() %></td>
        <td><%= bb.getQty() %></td>

        <!-- ✅ VERY IMPORTANT: bcode passed correctly -->
        <td>
            <a href="edit?bcode=<%= bb.getCode() %>">Edit</a>
            <a href="delete?bcode=<%=bb.getCode()%>">Delete</a>
        </td>
    </tr>
<%
        }
%>

</table>

<%
    }
%>

<br>
<a href="adminlogin.jsp">Back to Dashboard</a>

</body>
</html>
