<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="simplecrud.Colour" %>
<%
    Colour c = (Colour) request.getAttribute("colour");
    boolean isEdit = (c != null);
%>
<html>
<head>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<h2><%= isEdit ? "Edit Colour" : "Add Colour" %></h2>
<form action="<%= isEdit ? "UpdateColourServlet" : "AddColourServlet" %>" method="post">
    <% if (isEdit) { %>
    <input type="hidden" name="id" value="<%= c.getId() %>">
    <% } %>
    Name: <input type="text" name="name" value="<%= isEdit ? c.getName() : "" %>"><br><br>
    Hex Code: <input type="text" name="hex" value="<%= isEdit ? c.getHexCode() : "" %>"><br><br>
    <input type="submit" value="<%= isEdit ? "Update" : "Add" %>">
</form>
</body>
</html>
