<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="test.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>


<%
    BookBean bb = (BookBean) request.getAttribute("bbean");
    Integer total = (Integer) request.getAttribute("total");
%>

<h2>✅ Payment Successful</h2>

<p><b>Book Code:</b> <%= bb.getCode() %></p>
<p><b>Book Name:</b> <%= bb.getName() %></p>
<p><b>Author:</b> <%= bb.getAuthor() %></p>
<p><b>Price per Book:</b> ₹<%= bb.getPrice() %></p>

<p><b>Total Amount Paid:</b> ₹<%= total %></p>

<p><b>Remaining Stock:</b> <%= bb.getBookQty() %></p>

<a href="viewBook?code=<%= bb.getCode() %>">Buy More</a>

</body>
</html>