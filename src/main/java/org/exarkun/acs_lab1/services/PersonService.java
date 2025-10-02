package org.exarkun.acs_lab1.services;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import org.exarkun.acs_lab1.entities.Person;
import org.exarkun.acs_lab1.repositories.PersonRepository;

import java.util.List;

@Stateless
public class PersonService {

    @EJB
    private PersonRepository repository;

    public List<Person> findAll() {
        return repository.findAll();
    }

    public Person findById(Long id) {
        return repository.findById(id);
    }

    public void saveByFields(String fullName, Integer yearOfBirth, String email) {
        Person person = new Person();
        setByFields(person, fullName, yearOfBirth, email);
        repository.save(person);
    }

    public void updateByFields(Long id, String fullName, Integer yearOfBirth, String email) {
        Person person = repository.findById(id);
        setByFields(person, fullName, yearOfBirth, email);
        repository.update(person);
    }

    public void setByFields(Person person, String fullName, Integer yearOfBirth, String email) {
        person.setFullName(fullName);
        person.setYearOfBirth(yearOfBirth);
        person.setEmail(email);
    }

    public void deleteById(Long id) {
        Person person = repository.findById(id);
        if (person != null) {
            repository.delete(person);
        }
    }
}
