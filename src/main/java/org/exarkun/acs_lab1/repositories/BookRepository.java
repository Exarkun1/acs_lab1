package org.exarkun.acs_lab1.repositories;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.exarkun.acs_lab1.entities.Book;
import org.exarkun.acs_lab1.entities.Person;

import java.util.List;

@Stateless
public class BookRepository {

    @PersistenceContext
    private EntityManager em;

    public List<Book> findAll() {
        return em.createQuery("SELECT b FROM Book b", Book.class).getResultList();
    }

    public Book findById(Long id) {
        return em.find(Book.class, id);
    }

    public List<Book> findByPerson(Person person) {
        return em.createQuery("SELECT b FROM Book b WHERE b.person = ?1", Book.class)
                .setParameter(1, person).getResultList();
    }

    public void save(Book book) {
        em.persist(book);
        em.flush();
    }

    public void update(Book book) {
        em.merge(book);
        em.flush();
    }

    public void delete(Book book) {
        em.remove(book);
        em.flush();
    }
}
