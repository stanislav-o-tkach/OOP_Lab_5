public abstract class PassengerCarriage extends RailwayVehicle {
    private final int passengerCapacity;
    private final int comfortLevel;
    private final double weight;

    public PassengerCarriage(String serialNumber,double weight, int capacity, int comfort) {
        super(serialNumber);
        this.weight = weight;
        this.passengerCapacity = capacity;
        this.comfortLevel = comfort;
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    public int getComfortLevel() {
        return comfortLevel;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | Пасажирів: %d | Комфорт: %d",
                getType(), getSerialNumber(), passengerCapacity, comfortLevel);
    }
}