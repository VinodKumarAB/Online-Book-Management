<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import ="test.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
BookBean bb = (BookBean)request.getAttribute("bbean");
if(bb == null){
    out.println("BookBean is NULL. Servlet did not send data.");
    return;
}
%>

Book Code : <%=bb.getCode()%><br>
Book Name : <%=bb.getName()%><br>
Author : <%=bb.getAuthor()%><br>
Price : <%=bb.getPrice()%><br>
Available Qty : <%=bb.getQty()%><br>

<form action="finalbuy" method="post">
    <input type="hidden" name="code" value="<%=bb.getCode() %>">
    Required Books: <input type="text" name="reqQty">
    <input type="submit" value="BuyBooks">
</form>
<a href="Logout" class="btn btn-danger btn-lg m-2">
        Logout
    </a>
</body>
</html>