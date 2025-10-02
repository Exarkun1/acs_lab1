<%@ page import="java.util.List" %>
<%@ page import="org.exarkun.acs_lab1.entities.Book" %>
<%@ page import="org.exarkun.acs_lab1.entities.BookStatus" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Book page</title>
</head>
<body>
    <h1>The Book page</h1>
    <table>
        <thead>
        <tr>
            <th>Id</th>
            <th>Title</th>
            <th>Author</th>
            <th>Status</th>
        </tr>
        </thead>
        <%
            List<Book> books = (List<Book>) request.getAttribute("books");
            for (var book : books) {
        %>
        <tbody>
        <tr style="<%= book.getStatus() == BookStatus.NOT_AVAILABLE ? "color: red" : "" %>">
            <td><%= book.getId() %></td>
            <td><%= book.getTitle() %></td>
            <td><%= book.getAuthor() %></td>
            <td><%= book.getStatus().getName() %></td>
            <td>
                <a href="book?action=edit&id=<%= book.getId() %>">Edit</a>
                <a href="book?action=delete&id=<%= book.getId() %>">Delete</a>
            </td>
        </tr>
        </tbody>
        <%
            }
        %>
    </table>
    <a href="book?action=add">Add book</a><br/>
    <a href="hello">Back to menu</a>
</body>
</html>
