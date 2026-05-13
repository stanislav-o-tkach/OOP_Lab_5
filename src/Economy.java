public class Economy extends PassengerCarriage {

    public Economy(String sn) {
        super(sn, 543, 54, 1);
    }

    @Override
    public String getType() {
        return "Плацкарт";
    }
}