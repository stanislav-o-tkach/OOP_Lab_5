public abstract class RailwayVehicle {
    private final String serialNumber;

    public RailwayVehicle(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public abstract String getType();
}
