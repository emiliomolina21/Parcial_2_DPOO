package test;

import static org.junit.Assert.*;
import org.junit.Test;

import modelo.Parcial;
import excepciones.ExponenteNegativoException;
import excepciones.OverflowException;

public class ParcialTest {

    @Test
    public void testPotenciaNormal() throws Exception {
        Parcial parcial = new Parcial();
        assertEquals(8, parcial.potencia(2, 3));
    }

    @Test
    public void testPotenciaCero() throws Exception {
        Parcial parcial = new Parcial();
        assertEquals(1, parcial.potencia(5, 0));
    }

    @Test
    public void testBaseCero() throws Exception {
        Parcial parcial = new Parcial();
        assertEquals(0, parcial.potencia(0, 5));
    }

    @Test
    public void testExponenteNegativo() {
        Parcial parcial = new Parcial();

        try {
            parcial.potencia(2, -1);
            fail("problema debe ser Exponente Negativo");
        } catch (ExponenteNegativoException excepcion) {
            assertTrue(true);
        } catch (OverflowException excepcion) {
            fail("Lanzo la excepcion que no es");
        }
    }

    @Test
    public void testOverflow() {
        Parcial parcial = new Parcial();

        try {
            parcial.potencia(2, 31);
            fail("problema debe ser Overflow Exception");
        } catch (OverflowException excepcion) {
            assertTrue(true);
        } catch (ExponenteNegativoException excepcion) {
            fail("Lanzo la excepcion que no es");
        }
    }
}