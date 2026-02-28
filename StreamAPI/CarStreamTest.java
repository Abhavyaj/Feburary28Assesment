package StreamAPI;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CarStreamTest {

    public static void main(String[] args) {
        List<Owner> owners = CarRepository.getOwners();
        List<Car> cars = CarRepository.getCars();
        //Owners having no cars
        System.out.println("Owners with no cars:");
        List<String> list1 = owners.stream()
                .filter(owner -> owner.getCars() == null || owner.getCars().isEmpty())
                .map(Owner::getName)
                .toList();
        for (String s : list1) {
            System.out.println(s);
        }
        //owner name and number of cars
        System.out.println("\nOwner and number of cars:");
        Map<String, Integer> map = owners.stream()
                .collect(Collectors.toMap(
                        Owner::getName,
                        own -> own.getCars() == null ? 0 : own.getCars().size()
                ));
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        //Cars not owned by anyone
        System.out.println("\nCars not owned by anyone:");
        List<Car> list3 = cars.stream()
                .filter(car ->
                        owners.stream()
                                .noneMatch(owner ->
                                        owner.getCars() != null &&
                                        owner.getCars().contains(car)
                                )
                )
                .toList();
        for (Car c : list3) {
            System.out.println(c);
        }
    }
}