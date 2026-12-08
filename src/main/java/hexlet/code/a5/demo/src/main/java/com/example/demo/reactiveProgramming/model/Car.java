package com.example.demo.reactiveProgramming.model;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table(name = "cars")
@Getter
@Setter
@NoArgsConstructor
public class Car {
    @Id
    private Long id;

    private String model;

    private String color;

    public Car(String model, String color) {
        this.model = model;
        this.color = color;
    }
}
