package homework_2;

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        System.out.println("МАССИВЫ");

        int[] years = new int[50];
        Random random = new Random();
        int currentYear = 2025;

        for (int i = 0; i < years.length; i++) {
            years[i] = 2000 + random.nextInt(25);
        }

        System.out.println("машины, выпущенные после 2015 года: ");
        for (int year : years) {
            if (year > 2015) {
                System.out.print(year + " ");
            }
        }

        double averageAge = 0;
        for (int year : years) {
            averageAge += (currentYear - year);
        }
        averageAge /= years.length;

        System.out.println("\nсредний возраст авто: " + averageAge);


        System.out.println("\nКОЛЛЕКЦИИ");

        List<String> models = new ArrayList<>(Arrays.asList(
                "Toyota Camry",
                "BMW X5",
                "Tesla Model S",
                "Lada Niva",
                "BMW X5",
                "Tesla Model 3",
                "Toyota Camry"
        ));

        models.replaceAll(model ->
                model.contains("Tesla") ? "ELECTRO_CAR" : model
        );

        Set<String> uniqueModels = new HashSet<>(models);

        List<String> sortedModels = new ArrayList<>(uniqueModels);
        sortedModels.sort(Comparator.reverseOrder());

        System.out.println("Отсортированные модели:");
        sortedModels.forEach(System.out::println);

        Set<String> finalSet = new LinkedHashSet<>(sortedModels);


        System.out.println("\nequals / hashCode");

        Set<Car> carSet = new HashSet<>();

        carSet.add(new Car("VIN123", "Camry", "Toyota", 2020, 40000, 25000));
        carSet.add(new Car("VIN124", "X5", "BMW", 2022, 30000, 55000));
        carSet.add(new Car("VIN123", "Camry", "Toyota", 2020, 40000, 25000)); // дубликат

        System.out.println("Размер HashSet: " + carSet.size());

        List<Car> sortedCars = new ArrayList<>(carSet);
        Collections.sort(sortedCars);

        System.out.println("Отсортированные по году:");
        sortedCars.forEach(System.out::println);


        System.out.println("\nSTREAM API");

        List<Car> carList = new ArrayList<>();
        carList.add(new Car("VIN1", "Model S", "Tesla", 2023, 20000, 80000));
        carList.add(new Car("VIN2", "Camry", "Toyota", 2019, 60000, 20000));
        carList.add(new Car("VIN3", "X5", "BMW", 2022, 30000, 60000));
        carList.add(new Car("VIN4", "A6", "Audi", 2021, 45000, 50000));
        carList.add(new Car("VIN5", "Model 3", "Tesla", 2024, 10000, 75000));

        List<Car> lowMileage = carList.stream()
                .filter(car -> car.getMileage() < 50000)
                .collect(Collectors.toList());

        List<Car> sortedByPrice = lowMileage.stream()
                .sorted(Comparator.comparing(Car::getPrice).reversed())
                .collect(Collectors.toList());

        System.out.println("Топ-3 дорогих авто:");
        sortedByPrice.stream()
                .limit(3)
                .forEach(System.out::println);

        double avgMileage = carList.stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0);

        System.out.println("Средний пробег: " + avgMileage);

        Map<String, List<Car>> grouped =
                carList.stream()
                        .collect(Collectors.groupingBy(Car::getManufacturer));

        System.out.println("Группировка по производителю:");
        grouped.forEach((manufacturer, cars) -> {
            System.out.println(manufacturer + ":");
            cars.forEach(System.out::println);
        });
    }
}
