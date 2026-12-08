package com.example.demo.reactiveProgramming.api.controller;

import com.example.demo.reactiveProgramming.model.Car;
import com.example.demo.reactiveProgramming.service.CarService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/cars")
public class CarController {
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping
    public Flux<Car> findAll() {
        return carService.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Car> findById(@PathVariable Long id) {
        return carService.findById(id);
    }

    @PostMapping
    public Mono<Car> create(@RequestBody Car car) {
        return carService.create(car);
    }
}
