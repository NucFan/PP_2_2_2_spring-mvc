package web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.model.Car;
import web.service.CarService;
import web.service.CarServiceImpl;


import java.util.ArrayList;
import java.util.List;

@Controller
public class CarController {

    @GetMapping("/cars")
    public String getCars(@RequestParam("count") int count, Model model){
        List<Car> cars = new ArrayList<>();

        cars.add(new Car("VAZ", "black", 180));
        cars.add(new Car("Mazda", "yellow", 210));
        cars.add(new Car("Volvo", "white", 230));
        cars.add(new Car("KIA", "green", 190));
        cars.add(new Car("Ferrari", "red", 320));

        CarService carService = new CarServiceImpl();
        cars = carService.getCars(cars, count);
        model.addAttribute("car", cars);
        return "cars";
    }
}
