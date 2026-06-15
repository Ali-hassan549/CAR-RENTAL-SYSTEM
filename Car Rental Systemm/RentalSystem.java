import java.util.ArrayList;

public class RentalSystem {

    public static ArrayList<Car> cars = new ArrayList<>();

    static {
        cars.add(new Car("C1", "Bugatti Chiron", 450000));
        cars.add(new Car("C2", "Lamborghini Aventador", 350000));
        cars.add(new Car("C3", "Rolls-Royce Phantom", 300000));
        cars.add(new Car("C4", "Ferrari SF90 Stradale", 320000));
        cars.add(new Car("C5", "BMW i8 Roadster", 180000));
        cars.add(new Car("C6", "Mercedes AMG G 63", 220000));
        cars.add(new Car("C7", "Porsche 911 Turbo S", 240000));
        cars.add(new Car("C8", "Bentley Continental GT", 260000));
    }

    public static Car getCarById(String id) {
        for (Car c : cars) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }
}
