package web.dao;

import org.springframework.stereotype.Component;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CarDaoImpl implements CarDao{
    private List<Car> cars;
    {
        cars = new ArrayList<>();

        cars.add(new Car("VAZ", "black", 180));
        cars.add(new Car("Mazda", "yellow", 210));
        cars.add(new Car("Volvo", "white", 230));
        cars.add(new Car("KIA", "green", 190));
        cars.add(new Car("Ferrari", "red", 320));
    }

    @Override
    public List<Car> getCars(int count) {
        if (count <= 0 || count == 5) {
            return cars;
        }
        return cars.stream().limit(count).collect(Collectors.toList());
    }
}
