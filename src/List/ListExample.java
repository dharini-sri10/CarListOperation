package List;

import java.util.*;
import java.util.ArrayList;

public class ListExample {
    public static void main(String[] args) {
        List<String> cars = new ArrayList<>();

        cars.add("BMW");
        cars.add("Audi");
        cars.add("Honda");
        cars.add("Ford");
        cars.add("Volvo");
        System.out.println(cars);

        cars.add(1, "Tesla");
        System.out.println("After new data added: " + cars);

        cars.set(2, "Kwid");
        System.out.println("After updated: " + cars);

        cars.remove("Ford");
        System.out.println("After car removed: " + cars);

        System.out.println("Total No. of car: " + cars.size());

        System.out.println("Does BMW present? " + cars.contains("BMW"));

        if (cars.contains("Audi")) {
            System.out.println("Audi car is available");
        } else {
            System.out.println("Audi car not available");
        }

        Scanner sc = new Scanner(System.in);
        String car;

        while (true) {
            System.out.print("Enter the car name: ");
            car = sc.nextLine();

            if (car.isEmpty()) {
                System.out.println("Car name should be entered");
            } else {
                break;
            }
        }

        boolean found = false;
        for (String c : cars) {
            if (c.equalsIgnoreCase(car)) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("Car Found");
        } else {
            System.out.println("Car Not Found");
        }

        sc.close();

        Collections.sort(cars);
        System.out.println("Sorted Car: ");
        for (String data : cars) {
            System.out.println(data);
        }
    }
}



