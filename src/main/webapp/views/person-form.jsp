<%@ page import="org.exarkun.acs_lab1.entities.Person" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Person form</title>
</head>
<body>
    <%
        Person person = (Person) request.getAttribute("person");
        Long id = person.getId();
        String fullName = person.getFullName();
        Integer yearOfBirth = person.getYearOfBirth();
        String email = person.getEmail();
    %>
    <h1><%= id == null ? "New person" : "Edit person" %></h1>
    <form action="person" method="post">
        <input type="hidden" name="id" value="<%= id == null ? "" : id %>">
        <label for="full_name">Full name:</label>
        <input id="full_name" type="text" name="full_name" value="<%= fullName == null ? "" : fullName %>"><br/>
        <label for="year_of_birth">Year of birth:</label>
        <input id="year_of_birth" type="text" name="year_of_birth" value="<%= yearOfBirth == null ? "" : yearOfBirth.toString() %>"><br/>
        <label for="email">Email:</label>
        <input id="email" type="text" name="email" value="<%= email == null ? "" : email %>"><br/>
        <button type="submit" value="Save"></button>
    </form>
    <a href="person">Back to list</a>
</body>
</html>
