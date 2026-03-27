import com.joanmalonda.tema4gradle.Signo;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class SignoTest {

    @Test
    void testSignoPositivo() {
        int resultado = Signo.signo(10);
        assertEquals(1, resultado, "El signo de un número positivo debe ser 1");
    }

    @Test
    void testSignoNegativo() {
        int resultado = Signo.signo(-10);
        assertEquals(-1, resultado, "El signo de un número negativo debe ser -1");
    }

    @Test
    void testSignoCero() {
        int resultado = Signo.signo(0);
        assertEquals(0, resultado, "El signo de cero debe ser 0");
    }

    @Test
    void testSignoValoresLimites() {
        assertEquals(1, Signo.signo(Integer.MAX_VALUE));
        assertEquals(-1, Signo.signo(Integer.MIN_VALUE));
    }
}