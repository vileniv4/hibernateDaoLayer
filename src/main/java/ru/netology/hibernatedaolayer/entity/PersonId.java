package ru.netology.hibernatedaolayer.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Objects;

@Data
@NoArgsConstructor
@AllArgsConstructor
@jakarta.persistence.Embeddable // Помечаем как встраиваемый (слайд 24)
public class PersonId implements Serializable { // Обязательное требование слайда 26!

    private String name;
    private String surname;
    private int age;

    // Для составных ключей важно переопределить equals и hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PersonId personId = (PersonId) o;
        return age == personId.age && Objects.equals(name, personId.name) && Objects.equals(surname, personId.surname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surname, age);
    }
}
