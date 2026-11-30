
package cl.iplacex;

public class ServicioCalculadora {

    private final Calculadora calculadora;

    public ServicioCalculadora(Calculadora calculadora) {
        this.calculadora = calculadora;
    }

    public int calcular(String operacion, int numeroUno, int numeroDos) {
        if ("sumar".equals(operacion)) {
            return calculadora.sumar(numeroUno, numeroDos);
        }

        if ("restar".equals(operacion)) {
            return calculadora.restar(numeroUno, numeroDos);
        }

        throw new IllegalArgumentException("Operación no válida");
    }
}
