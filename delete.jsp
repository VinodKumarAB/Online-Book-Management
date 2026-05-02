<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import=" test.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
String msg = (String) request.getAttribute("msg");
if (msg != null) {
    out.println(msg + "<br><br>");
}
%>

<form action="delete" method="get">
    Book Code:
    <input type="text" name="bcode" required>
    <br><br>
    <input type="submit" value="Delete"
           onclick="return confirm('Are you sure?')">
</form>
</body>
</html>