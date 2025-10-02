package org.exarkun.acs_lab1.servlets;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.exarkun.acs_lab1.entities.Book;
import org.exarkun.acs_lab1.services.BookService;

import java.io.IOException;
import java.util.List;

@WebServlet("/book")
public class BookServlet extends HttpServlet {

    @EJB
    private BookService bookService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "add" -> {
                request.setAttribute("book", new Book());
                request.getRequestDispatcher("/views/book-form.jsp").forward(request, response);
            } case "edit" -> {
                Long id = Long.parseLong(request.getParameter("id"));
                Book book = bookService.findById(id);
                request.setAttribute("book", book);
                request.getRequestDispatcher("/views/book-form.jsp").forward(request, response);
            } case "delete" -> {
                Long id = Long.parseLong(request.getParameter("id"));
                bookService.deleteById(id);
                response.sendRedirect("book");
            } default -> {
                String personId = request.getParameter("person_id");
                List<Book> books;
                if (personId == null || personId.isEmpty()) {
                    books = bookService.findAll();
                } else {
                    books = bookService.findByPersonId(Long.parseLong(personId));
                }
                request.setAttribute("books", books);
                request.getRequestDispatcher("/views/books.jsp").forward(request, response);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String id = request.getParameter("id");
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String personId = request.getParameter("person_id");
        if (id == null || id.isEmpty()) {
            bookService.saveByFields(
                    title, author,
                    personId == null || personId.isEmpty() ? null : Long.parseLong(personId)
            );
        } else {
            bookService.updateByFields(
                    Long.parseLong(id), title, author,
                    personId == null || personId.isEmpty() ? null : Long.parseLong(personId)
            );
        }
        response.sendRedirect("book");
    }
}
