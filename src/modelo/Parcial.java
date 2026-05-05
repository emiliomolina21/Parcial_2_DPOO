package modelo;

import excepciones.ExponenteNegativoException;
import excepciones.OverflowException;

public class Parcial {

    public int potencia(int valor1, int valor2) throws ExponenteNegativoException, OverflowException {

        if (valor2 < 0) {
            throw new ExponenteNegativoException("Exponente  es negativo");
        }
//g
        int resultado = 1;

        for (int i = 0; i < valor2; i++) {
            if (valor1 != 0 && resultado > Integer.MAX_VALUE / valor1) {
                throw new OverflowException("excedio el limite");
            }

            resultado *= valor1;
        }

        return resultado;
    }
} 
