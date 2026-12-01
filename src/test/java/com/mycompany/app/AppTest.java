package com.mycompany.app;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */
    @Test
    public void shouldAnswerWithTrue() {
      assertTrue(true);
    }

    @Test
    public void comprobarSuma() {
      assertEquals(App.sumar(3,5), 8);
      assertEquals(App.sumar(3,-2), 1);
      assertEquals(App.sumar(-6,-20), -26);
    }

    @Test
    public void comprobarResta() {
      assertEquals(App.restar(3,5), -2);
      assertEquals(App.restar(3,-2), 5);
      assertEquals(App.restar(-6,-20), 14);
    }

    @Test
    public void comprobarMultiplicacion() {
      assertEquals(App.multiplicar(3,5), 15);
      assertEquals(App.multiplicar(3,2), 6);
      assertEquals(App.multiplicar(2,4), 8);
    }

    @Test
    public void comprobarDivision() {
      assertEquals(App.dividir(4,2), 2);
      assertEquals(App.dividir(8,4), 2);
      assertEquals(App.dividir(9,3), 3);
    }
}
