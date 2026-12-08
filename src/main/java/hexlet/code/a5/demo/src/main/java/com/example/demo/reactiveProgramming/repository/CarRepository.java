package com.example.demo.reactiveProgramming.repository;

import com.example.demo.reactiveProgramming.model.Car;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarRepository extends ReactiveCrudRepository<Car, Long> {

}
