package org.exarkun.acs_lab1.services;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import org.exarkun.acs_lab1.entities.Book;
import org.exarkun.acs_lab1.entities.BookStatus;
import org.exarkun.acs_lab1.entities.Person;
import org.exarkun.acs_lab1.repositories.BookRepository;
import org.exarkun.acs_lab1.repositories.PersonRepository;

import java.util.List;

@Stateless
public class BookService {

    @EJB
    private BookRepository repository;

    @EJB
    private PersonRepository personRepository;

    public List<Book> findAll() {
        return repository.findAll();
    }

    public Book findById(Long id) {
        return repository.findById(id);
    }

    public List<Book> findByPersonId(Long personId) {
        Person person = personRepository.findById(personId);
        return repository.findByPerson(person);
    }

    public void saveByFields(String title, String author, Long personId) {
        Book book = new Book();
        setByFields(book, title, author, personId);
        repository.save(book);
    }

    public void updateByFields(Long id, String title, String author, Long personId) {
        Book book = repository.findById(id);
        setByFields(book, title, author, personId);
        repository.update(book);
    }

    public void setByFields(Book book, String title, String author, Long personId) {
        book.setTitle(title);
        book.setAuthor(author);
        Person person = personId == null ? null : personRepository.findById(personId);
        book.setPerson(person);
        if (person != null) {
            book.setStatus(BookStatus.NOT_AVAILABLE);
        } else {
            book.setStatus(BookStatus.AVAILABLE);
        }
    }

    public void deleteById(Long id) {
        Book book = repository.findById(id);
        if (book != null) {
            repository.delete(book);
        }
    }
}
