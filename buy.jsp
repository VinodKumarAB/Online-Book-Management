<%@ page import="test.BookBean" %>
<%
BookBean bb = (BookBean) request.getAttribute("bbean");
%>

<h3>Buy Book</h3>

<form action="buy" method="post">

    <input type="hidden" name="code" value="<%=bb.getCode()%>">

    Enter Quantity:
    <input type="number" name="qty" required>

    <input type="submit" value="Buy">

</form>
