package s01.pythonport;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class FactorialTest {
    @Test
    void computesFive() {
        assertEquals(120L, Factorial.factorial(5));
    }

    @Test
    void noOverflow() {
        assertEquals(1307674368000L, Factorial.factorial(15));
    }
}
