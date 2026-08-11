package com.mlkbrv.demo1.entity;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cats",
uniqueConstraints = {
        @UniqueConstraint(
                name = "uk_cat_name_age",
                columnNames = {"name","age"}
        )
})
@Builder
@JsonPropertyOrder({"id","name","age","weight"})
public class Cat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name",unique = true)
    private String name;

    @Column(name = "age")
    private int age;

    @Column(name = "weight")
    private int weight;

    public Cat(String name, int age, int weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "Cat{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", weight=" + weight +
                '}';
    }
}
