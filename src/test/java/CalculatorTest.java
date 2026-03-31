import org.assertj.core.api.Assertions;
import org.example.Adder;
import org.example.Calculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import static org.assertj.core.api.Assertions.*;

import static org.mockito.Mockito.when;

/**
 * Adder를 Mocking을 통해 테스트하자!
 */
public class CalculatorTest {
    /* 매번 메서드 호출시 초기화됨 */
    @Mock
    private Adder adder = Mockito.mock(Adder.class);

    @BeforeEach
    public void setUp() {
        // multiply에서 for loop 연산에 adder를 쓰고있어서 공통적으로 적용해줘야한다.
        when(adder.add(0, 1)).thenReturn(1);
        when(adder.add(1, 1)).thenReturn(2);
        when(adder.add(2, 1)).thenReturn(3);
        when(adder.add(3, 1)).thenReturn(4);
    }

    @Test
    public void given_ab모두양수_whenAdd_thenReturn양수() {
        when(adder.add(1, 1)).thenReturn(2);
        Calculator calculator = new Calculator(adder);
        int result = calculator.add(1, 1);

        Assertions.assertThat(result).isEqualTo(2);
    }

    @Test
    public void given_ab모두음수_whenAdd_thenReturn음수() {
        when(adder.add(-1, -1)).thenReturn(-2);
        Calculator calculator = new Calculator(adder);
        int result = calculator.add(-1, -1);

        Assertions.assertThat(result).isEqualTo(-2);
    }

    @Test
    public void given_a양수b음수_whenSubtract_thenReturn양수() {
        when(adder.add(1, 1)).thenReturn(2);
        Calculator calculator = new Calculator(adder);
        int result = calculator.subtract(1, -1);

        Assertions.assertThat(result).isEqualTo(2);
    }

    @Test
    public void given_a음수b양수_whenSubtract_thenReturn음수() {
        when(adder.add(-1, -1)).thenReturn(-2);
        Calculator calculator = new Calculator(adder);
        int result = calculator.subtract(-1, 1);

        Assertions.assertThat(result).isEqualTo(-2);
    }

    @Test
    public void givenZeroA_whenMultiply_thenReturnZero() {
        when(adder.add(0, 0)).thenReturn(0);
        Calculator calculator = new Calculator(adder);
        int result = calculator.multiply(0, 2);

        Assertions.assertThat(result).isEqualTo(0);
    }

    @Test
    public void givenZeroB_whenMultiply_thenReturnZero() {
        when(adder.add(0, 2)).thenReturn(2);
        when(adder.add(2, 2)).thenReturn(4);
        Calculator calculator = new Calculator(adder);
        int result = calculator.multiply(2, 0);

        Assertions.assertThat(result).isEqualTo(0);
    }

    @Test
    public void givenOne_whenMultiply_thenReturnSameNumber() {
        when(adder.add(0, 2)).thenReturn(2);
        Calculator calculator = new Calculator(adder);
        int result = calculator.multiply(2, 1);

        Assertions.assertThat(result).isEqualTo(2);
    }
    
    @Test
    public void givenAB모두음수_whenMultiply_thenReturn양수() {
        when(adder.add(0, 2)).thenReturn(2);
        when(adder.add(2, 2)).thenReturn(4);
        Calculator calculator = new Calculator(adder);
        int result = calculator.multiply(-2, -2);

        Assertions.assertThat(result).isEqualTo(4);
    }

    @Test
    public void givenA만음수_whenMultiply_thenReturn음수() {
        when(adder.add(0, -2)).thenReturn(-2);
        when(adder.add(-2, -2)).thenReturn(-4);
        Calculator calculator = new Calculator(adder);
        int result = calculator.multiply(-2, 2);

        Assertions.assertThat(result).isEqualTo(-4);
    }
}
