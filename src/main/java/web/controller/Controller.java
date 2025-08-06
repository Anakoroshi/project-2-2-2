package web.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.model.Car;
import web.service.CarService;

import java.util.List;

@org.springframework.stereotype.Controller
public class Controller {

    private final CarService carService;

    public Controller(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/")
    public String cars() {
        return "cars";
    }
}
