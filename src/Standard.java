public class Standard extends PassengerCarriage {

    public Standard(String sn) {
        super(sn, 453, 36, 3);
    }

    @Override
    public String getType() {
        return "Купе";
    }
}
