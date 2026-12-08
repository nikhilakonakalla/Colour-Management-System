<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*, simplecrud.Colour" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Colour List</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<div class="container">
    <h2>🎨 Colour List</h2>
    <a href="form.jsp">➕ Add New Colour</a>

    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Hex</th>
            <th>Actions</th>
        </tr>
        <%
            List<Colour> colours = (List<Colour>) request.getAttribute("colours");
            for (Colour c : colours) {
        %>
        <tr>
            <td><%= c.getId() %></td>
            <td><%= c.getName() %></td>
            <td><%= c.getHexCode() %></td>
            <td class="actions">
                <a href="EditColourServlet?id=<%= c.getId() %>">✏️ Edit</a>
                <a href="DeleteColourServlet?id=<%= c.getId() %>">🗑️ Delete</a>
            </td>
        </tr>
        <% } %>
    </table>
</div>
</body>
</html>