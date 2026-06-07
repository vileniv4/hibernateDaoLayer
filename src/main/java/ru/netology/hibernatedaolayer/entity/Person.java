package ru.netology.hibernatedaolayer.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "persons", indexes = {
        // Создаем индекс на колонку city_of_living
        @Index(name = "idx_city_of_living", columnList = "city_of_living")
})
public class Person {

    @EmbeddedId // Встраиваем составной ключ
    private PersonId id;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "city_of_living")
    private String cityOfLiving;
}