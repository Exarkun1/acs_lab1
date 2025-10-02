<%@ page import="org.exarkun.acs_lab1.entities.Person" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Person page</title>
</head>
<body>
    <h1>The Person page</h1>
    <table>
        <thead>
        <tr>
            <th>Id</th>
            <th>Full Name</th>
            <th>Year of birth</th>
            <th>Email</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<Person> persons = (List<Person>) request.getAttribute("persons");
            for (var person : persons) {
        %>
        <tr>
            <td><%= person.getId() %></td>
            <td><%= person.getFullName() %></td>
            <td><%= person.getYearOfBirth() %></td>
            <td><%= person.getEmail() %></td>
            <td>
                <a href="person?action=edit&id=<%= person.getId() %>">Edit</a>
                <a href="person?action=delete&id=<%= person.getId() %>">Delete</a>
                <a href="book?person_id=<%= person.getId() %>">Books</a>
            </td>
        </tr>
        <%
            }
        %>
        </tbody>
    </table>
    <a href="person?action=add">Add person</a><br/>
    <a href="hello">Back to menu</a>
</body>
</html>
