<%@ page import="org.exarkun.acs_lab1.entities.Book" %>
<%@ page import="org.exarkun.acs_lab1.entities.Person" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Book form</title>
</head>
<body>
    <%
        Book book = (Book) request.getAttribute("book");
        Long id = book.getId();
        String title = book.getTitle();
        String author = book.getAuthor();
        Person person = book.getPerson();
    %>
    <h1><%= id == null ? "New book" : "Edit book" %></h1>
    <form action="book" method="post">
        <input type="hidden" name="id" value="<%= id == null ? "" : id %>">
        <label for="title">Title:</label>
        <input id="title" type="text" name="title" value="<%= title == null ? "" : title %>"><br/>
        <label for="author">Author:</label>
        <input id="author" type="text" name="author" value="<%= author == null ? "" : author %>"><br/>
        <label for="person_id">Person id:</label>
        <input id="person_id" type="text" name="person_id" value="<%= person == null ? "" : person.getId().toString() %>"><br/>
        <button type="submit" value="Save"></button>
    </form>
    <a href="book">Back to list</a>
</body>
</html>
