package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;
import java.util.Arrays;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {
    private final List<Car> cars = Arrays.asList(
            new Car("Honda", 2020, "Black"),
            new Car("Ford", 2010, "Yellow"),
            new Car("Kia", 2019, "Red"),
            new Car("BMW", 2022, "White"),
            new Car("Audi", 2015, "Purple")
    );

    @Override
    public List<Car> getCars(Integer count) {
        if (count == null || count >= cars.size()) {
        return cars;
        }
        return cars.subList(0, count);
    }
}
