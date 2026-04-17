import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SalesDataUtilityTest {

    double[][] data = {
            {1.0, 2.0, 3.0},
            {4.0, 5.0},
            {6.0, 7.0, 8.0, 9.0}
    };

    @Test
    public void testGetTotal() {
        assertEquals(45.0, SalesDataUtility.getTotal(data), 0.001);
    }

    @Test
    public void testGetAverage() {
        assertEquals(5.0, SalesDataUtility.getAverage(data), 0.001);
    }

    @Test
    public void testGetRowTotalRow0() {
        assertEquals(6.0, SalesDataUtility.getRowTotal(data, 0), 0.001);
    }

    @Test
    public void testGetRowTotalRow1() {
        assertEquals(9.0, SalesDataUtility.getRowTotal(data, 1), 0.001);
    }

    @Test
    public void testGetRowTotalRow2() {
        assertEquals(30.0, SalesDataUtility.getRowTotal(data, 2), 0.001);
    }

    @Test
    public void testGetHighestInArray() {
        assertEquals(9.0, SalesDataUtility.getHighestInArray(data), 0.001);
    }

    @Test
    public void testGetLowestInArray() {
        assertEquals(1.0, SalesDataUtility.getLowestInArray(data), 0.001);
    }
}