package org.exarkun.acs_lab1.repositories;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.exarkun.acs_lab1.entities.Person;

import java.util.List;

@Stateless
public class PersonRepository {

    @PersistenceContext
    private EntityManager em;

    public List<Person> findAll() {
        return em.createQuery("SELECT p FROM Person p", Person.class).getResultList();
    }

    public Person findById(Long id) {
        return em.find(Person.class, id);
    }

    public void save(Person person) {
        em.persist(person);
        em.flush();
    }

    public void update(Person person) {
        em.merge(person);
        em.flush();
    }

    public void delete(Person person) {
        em.remove(person);
        em.flush();
    }
}
