
package cl.iplacex;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ServicioCalculadoraIT {

    @Test
    void integraServicioConCalculadoraParaSumar() {
        Calculadora calculadora = new Calculadora();
        ServicioCalculadora servicio = new ServicioCalculadora(calculadora);

        int resultado = servicio.calcular("sumar", 2, 3);

        assertEquals(5, resultado);
    }

    @Test
    void integraServicioConCalculadoraParaRestar() {
        Calculadora calculadora = new Calculadora();
        ServicioCalculadora servicio = new ServicioCalculadora(calculadora);

        int resultado = servicio.calcular("restar", 5, 2);

        assertEquals(3, resultado);
    }

    @Test
    void rechazaOperacionNoValida() {
        Calculadora calculadora = new Calculadora();
        ServicioCalculadora servicio = new ServicioCalculadora(calculadora);

        assertThrows(IllegalArgumentException.class, () ->
                servicio.calcular("multiplicar", 2, 3)
        );
    }
}
