package ru.netology.hibernatedaolayer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.netology.hibernatedaolayer.entity.Person;
import ru.netology.hibernatedaolayer.entity.PersonId;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonId> {

    // Поиск по городу
    List<Person> findByCityOfLiving(String city);

    // Поиск людей младше переданного возраста, отсортированных по возрастанию
    // Так как age лежит внутри @EmbeddedId, мы обращаемся к нему через id.age
    List<Person> findByIdAgeLessThanOrderByIdAgeAsc(int age);

    // Поиск по имени и фамилии (возвращаем Optional)
    Optional<Person> findByIdNameAndIdSurname(String name, String surname);
}