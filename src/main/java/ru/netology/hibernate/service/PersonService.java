package ru.netology.hibernate.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.netology.hibernate.entity.Person;
import ru.netology.hibernate.entity.PersonId;
import ru.netology.hibernate.repository.PersonRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {

    @Autowired
    private PersonRepository personRepository;

    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }

    public Optional<Person> getPersonById(PersonId id) {
        return personRepository.findById(id);
    }

    public Person savePerson(Person person) {
        return personRepository.save(person);
    }

    public void deletePerson(PersonId id) {
        personRepository.deleteById(id);
    }

    public List<Person> getPersonsByCity(String city) {
        return personRepository.findPersonsByCityIgnoreCase(city);
    }

    public List<Person> getPersonsYoungerThan(int age) {
        return personRepository.findByIdAgeLessThanOrderByIdAgeAsc(age);
    }

    public Optional<Person> getPersonByNameAndSurname(String name, String surname) {
        return personRepository.findByIdNameAndIdSurname(name, surname);
    }
}