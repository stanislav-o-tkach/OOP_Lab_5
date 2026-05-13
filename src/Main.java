import java.util.*;

void main() {
    try {
        Train myTrain = new Train();
        myTrain.addCarriage(new Economy("SN-001"));
        myTrain.addCarriage(new Luxury("SN-999"));
        myTrain.addCarriage(new Standard("SN-050"));

        myTrain.calculate();

        System.out.println("\n--- Склад потягу (сортування за комфортом) ---");
        myTrain.sortByComfort();
        myTrain.printInfo();

        System.out.println("\n--- Пошук вагонів (місткість 30-60 осіб) ---");
        List<PassengerCarriage> found = myTrain.findByPassengerRange(30, 60);
        found.forEach(System.out::println);

    } catch (Exception e) {
        System.out.println("Виникла помилка: " + e.getMessage());
    }
}