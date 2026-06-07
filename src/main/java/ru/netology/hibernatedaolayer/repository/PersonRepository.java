package ru.netology.hibernatedaolayer.repository;

import org.springframework.stereotype.Repository;
import ru.netology.hibernatedaolayer.entity.Person;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Repository
public class PersonRepository {

    // Инжектируем именно через @PersistenceContext, а не @Autowired!
    // Это гарантирует потокобезопасность
    @PersistenceContext
    private EntityManager entityManager;

    /**
     * Эффективно находим людей по городу.
     * Благодаря индексу idx_city_of_living, БД не будет делать Full Table Scan.
     */
    public List<Person> getPersonsByCity(String city) {
        // Используем JPQL: работаем с объектами (Person), а не с таблицами
        String jpql = "SELECT p FROM Person p WHERE p.cityOfLiving = :city";

        return entityManager.createQuery(jpql, Person.class)
                .setParameter("city", city)
                .getResultList();
    }

    // Метод для сохранения, чтобы мы могли добавить тестовые данные
    public void save(Person person) {
        entityManager.persist(person);
    }
}
