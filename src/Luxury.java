public class Luxury extends PassengerCarriage {

    public Luxury(String sn) {
        super(sn, 234, 18, 5);
    }

    @Override
    public String getType() {
        return "СВ/Люкс";
    }
}