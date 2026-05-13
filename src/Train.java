import java.util.*;

public class Train {
    private final List<PassengerCarriage> carriages = new ArrayList<>();

    public void addCarriage(PassengerCarriage c) {
        if (c == null) throw new IllegalArgumentException("Вагон не може бути null");
        carriages.add(c);
    }

    public void printInfo() {
        if (carriages.isEmpty()) {
            System.out.println("Потяг порожній.");
        } else {
            carriages.forEach(System.out::println);
        }
    }

    public int getTotalPassengers() {
        int total = 0;
        for (PassengerCarriage c : carriages) {
            total += c.getPassengerCapacity();
        }
        return total;
    }

    public List<PassengerCarriage> getCarriages() {
        return new ArrayList<>(carriages);
    }

    public void sortByComfort() {
        carriages.sort(Comparator.comparingInt(PassengerCarriage::getComfortLevel).reversed());
    }

    public void calculate() {
        int totalPassengers = 0;
        double totalBaggage = 0;

        for (PassengerCarriage c : carriages) {
            totalPassengers += c.getPassengerCapacity();
            totalBaggage += c.getWeight();
        }

        System.out.println("Загальна чисельність пасажирів: " + totalPassengers);
        System.out.println("Загальна вага багажу: " + totalBaggage + " кг");
    }

    public List<PassengerCarriage> findByPassengerRange(int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("Мінімальне значення більше за максимальне");
        }
        List<PassengerCarriage> result = new ArrayList<>();
        for (PassengerCarriage c : carriages) {
            if (c.getPassengerCapacity() >= min && c.getPassengerCapacity() <= max) {
                result.add(c);
            }
        }
        return result;
    }
}