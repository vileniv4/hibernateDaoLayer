package ru.netology.hibernatedaolayer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.hibernatedaolayer.entity.Person;
import ru.netology.hibernatedaolayer.repository.PersonRepository;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository personRepository;

    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    // Поиск по городу
    @GetMapping("/by-city")
    public List<Person> getByCity(@RequestParam String city) {
        return personRepository.findByCityOfLiving(city);
    }

    // Поиск тех, кто младше указанного возраста (отсортировано)
    @GetMapping("/younger-than")
    public List<Person> getYoungerThan(@RequestParam int age) {
        return personRepository.findByIdAgeLessThanOrderByIdAgeAsc(age);
    }

    // Поиск по имени и фамилии (возвращаем Optional)
    @GetMapping("/by-full-name")
    public ResponseEntity<Person> getByFullName(@RequestParam String name, @RequestParam String surname) {
        return personRepository.findByIdNameAndIdSurname(name, surname)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}