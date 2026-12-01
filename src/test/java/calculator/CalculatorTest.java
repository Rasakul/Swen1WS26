package calculator;

import at.technikum.calculator.Calculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class CalculatorTest {

    @Test
    public void whenRegularAdd_thenAllOK() {
        //given
        final Calculator calculator = new Calculator();
        final int a = 5;
        final int b = 5;

        //when
        final int result = calculator.add(a, b);

        //then
        assertEquals(10, result);
    }

    @Test
    public void whenGivenZero_thenException() {
        //given
        final Calculator calculator = new Calculator();
        final double a = 5;
        final double b = 0;

        //when & then
        assertThrows(IllegalArgumentException.class,
                () -> calculator.div(a, b)
        );
    }

}
