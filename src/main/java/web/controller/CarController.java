package web.controller;

import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.service.CarService;

@org.springframework.stereotype.Controller
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/cars")
    public String cars(@RequestParam(value = "count", required = false) Integer count, ModelMap model) {
        if (count == null || count >= 5) {
            count = null;
        }
        model.addAttribute("cars", carService.getCars(count));
        return "cars";
    }
}
