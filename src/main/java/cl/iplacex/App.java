package cl.iplacex;

public class App {
    public static void main(String[] args) {

        if (args.length != 3) {
            System.err.println("Uso: sumar|restar numero1 numero2");
            System.exit(1);
        }

        try {
            String operacion = args[0];
            int numeroUno = Integer.parseInt(args[1]);
            int numeroDos = Integer.parseInt(args[2]);

            Calculadora calculadora = new Calculadora();
            ServicioCalculadora servicio = new ServicioCalculadora(calculadora);

            int resultado = servicio.calcular(
                operacion, numeroUno, numeroDos
            );

            System.out.println("Resultado: " + resultado);

        } catch (NumberFormatException e) {
            System.err.println("Error: los números deben ser enteros.");
            System.exit(1);

        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }
}
