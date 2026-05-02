<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="test.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

</head>
<body>
<%
AdminBean ab=(AdminBean)session.getAttribute("abean");
String msg=(String)request.getAttribute("msg");
out.println("page belong to:"+ab.getfName()+"<br>");
out.println(msg);
%>



<div class="container mt-5 text-center">
    <h3 class="mb-4">Book Management</h3>

    <a href="Book.html" class="btn btn-primary btn-lg m-2">
        Add Book Details
    </a>

    <a href="view1" class="btn btn-success btn-lg m-2">
        View Book Details
    </a>

    <a href="logout" class="btn btn-danger btn-lg m-2">
        Logout
    </a>
</div>
</body>
</html>