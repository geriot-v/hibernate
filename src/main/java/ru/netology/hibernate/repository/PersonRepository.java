package ru.netology.hibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.netology.hibernate.entity.Person;
import ru.netology.hibernate.entity.PersonId;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonId> {

    List<Person> findByIdAgeLessThanOrderByIdAgeAsc(int age);


    Optional<Person> findByIdNameAndIdSurname(String name, String surname);


    @Query("SELECT p FROM Person p WHERE UPPER(p.cityOfLiving) = UPPER(:city)")
    List<Person> findPersonsByCityIgnoreCase(@Param("city") String city);
}