package ru.netology.hibernate.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.netology.hibernate.entity.Person;
import ru.netology.hibernate.entity.PersonId;
import ru.netology.hibernate.service.PersonService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
public class PersonController {

    @Autowired
    private PersonService personService;

    @GetMapping
    public List<Person> getAllPersons() {
        return personService.getAllPersons();
    }

    @GetMapping("/{name}/{surname}/{age}")
    public Optional<Person> getPerson(
            @PathVariable String name,
            @PathVariable String surname,
            @PathVariable int age) {
        return personService.getPersonById(new PersonId(name, surname, age));
    }

    @PostMapping
    public Person createPerson(@RequestBody Person person) {
        return personService.savePerson(person);
    }

    @DeleteMapping("/{name}/{surname}/{age}")
    public void deletePerson(
            @PathVariable String name,
            @PathVariable String surname,
            @PathVariable int age) {
        personService.deletePerson(new PersonId(name, surname, age));
    }

    @GetMapping("/by-city")
    public List<Person> getPersonsByCity(@RequestParam String city) {
        return personService.getPersonsByCity(city);
    }

    @GetMapping("/younger-than")
    public List<Person> getPersonsYoungerThan(@RequestParam int age) {
        return personService.getPersonsYoungerThan(age);
    }

    @GetMapping("/by-name")
    public Optional<Person> getPersonByNameAndSurname(
            @RequestParam String name,
            @RequestParam String surname) {
        return personService.getPersonByNameAndSurname(name, surname);
    }
}