import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class TrainTest {
    private Train train;

    @BeforeEach
    void setUp() {
        train = new Train();
        train.addCarriage(new Economy("E1"));
        train.addCarriage(new Standard("C1"));
        train.addCarriage(new Luxury("V1"));
    }

    @Test
    void testTotalPassengers() {
        assertEquals(108, train.getTotalPassengers(), "Загальна кількість пасажирів має бути 108");
    }

    @Test
    void testSortingByComfort() {
        train.sortByComfort();
        assertEquals(5, train.getCarriages().get(0).getComfortLevel());
        assertEquals(1, train.getCarriages().get(2).getComfortLevel());
    }

    @Test
    void testFindByRange() {
        List<PassengerCarriage> result = train.findByPassengerRange(30, 40);
        assertEquals(1, result.size());
        assertTrue(result.get(0) instanceof Standard);
    }
}