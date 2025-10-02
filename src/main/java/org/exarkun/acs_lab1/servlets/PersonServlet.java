package org.exarkun.acs_lab1.servlets;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.exarkun.acs_lab1.entities.Person;
import org.exarkun.acs_lab1.services.PersonService;

import java.io.IOException;
import java.util.List;

@WebServlet("/person")
public class PersonServlet extends HttpServlet {

    @EJB
    private PersonService personService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "add" -> {
                request.setAttribute("person", new Person());
                request.getRequestDispatcher("/views/person-form.jsp").forward(request, response);
            } case "edit" -> {
                Long id = Long.parseLong(request.getParameter("id"));
                Person person = personService.findById(id);
                request.setAttribute("person", person);
                request.getRequestDispatcher("/views/person-form.jsp").forward(request, response);
            } case "delete" -> {
                Long id = Long.parseLong(request.getParameter("id"));
                personService.deleteById(id);
                response.sendRedirect("person");
            } default -> {
                List<Person> persons = personService.findAll();
                request.setAttribute("persons", persons);
                request.getRequestDispatcher("/views/persons.jsp").forward(request, response);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String id = request.getParameter("id");
        String fullName = request.getParameter("full_name");
        String yearOfBirth = request.getParameter("year_of_birth");
        String email = request.getParameter("email");
        if (id == null || id.isEmpty()) {
            personService.saveByFields(fullName, Integer.parseInt(yearOfBirth), email);
        } else {
            personService.updateByFields(Long.parseLong(id), fullName, Integer.parseInt(yearOfBirth), email);
        }
        response.sendRedirect("person");
    }
}
