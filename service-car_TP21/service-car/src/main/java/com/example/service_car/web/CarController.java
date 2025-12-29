package com.example.service_car.web;

import com.example.service_car.entities.Car;
import com.example.service_car.repositories.CarRepository;
import com.example.service_car.services.ClientApi;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarRepository repository;
    private final ClientApi clientApi;

    public CarController(CarRepository repository, ClientApi clientApi) {
        this.repository = repository;
        this.clientApi = clientApi;
    }

    @PostMapping
    public Car saveCar(@RequestBody Car car) {
        return repository.save(car);
    }

    @GetMapping
    public List<Car> getAllCars() {
        List<Car> cars = repository.findAll();
        for (Car car : cars) {
            if (car.getClientId() != null) {
                car.setClient(clientApi.findClientById(car.getClientId()));
            }
        }
        return cars;
    }

    @GetMapping("/byClient/{clientId}")
    public List<Car> getCarsByClient(@PathVariable Long clientId) {
        List<Car> cars = repository.findByClientId(clientId);
        for (Car car : cars) {
            car.setClient(clientApi.findClientById(clientId));
        }
        return cars;
    }
}
