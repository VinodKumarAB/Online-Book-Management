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
CustomerBean ab=(CustomerBean)session.getAttribute("abean");
BookBean bb=(BookBean)request.getAttribute("bbean");
out.println("Page belong to:"+ab.getfName()+"<br>");
%>
<form action="update" method="post">
<input type="hidden" name="bcode" value="<%=bb.getCode() %>"><br>
BookPrice:<input type="text" name="bprice" value="<%=bb.getPrice() %>"><br>
BookQty:<input type="text" name="bqty" value="<%=bb.getQty() %>"><br>
<input type="submit" value="Buybooks">
</body>
</html>