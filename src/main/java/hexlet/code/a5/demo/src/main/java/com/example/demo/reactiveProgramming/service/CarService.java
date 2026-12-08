package com.example.demo.reactiveProgramming.service;

import com.example.demo.reactiveProgramming.model.Car;
import com.example.demo.reactiveProgramming.repository.CarRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CarService {
    private final CarRepository carRepository;

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public Flux<Car> findAll() {
        return carRepository.findAll();
    }

    public Mono<Car> create(Car car) {
        return carRepository.save(car);
    }

    public Mono<Car> findById(Long id) {
        return carRepository.findById(id);
    }
}
