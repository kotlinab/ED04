package cuentas;


/**
 * Clase principal que ejecuta la simulación de operaciones bancarias.
 * <p>
 * Esta clase contiene el punto de entrada del programa y coordina las
 * llamadas a los métodos de gestión de cuentas.
 * </p>
 * * @author Marcos González Torresá
 * @version 1.0
 */
public class Main {

    /**
     * Método principal (punto de entrada) que inicia la ejecución de la aplicación.
     * * @param args Argumentos de la línea de comandos (no utilizados en esta aplicación).
     */
    public static void main(String[] args) {
        operativa_cuenta(2300f);
    }

    /**
     * Realiza una serie de operaciones predefinidas sobre una cuenta bancaria.
     * <p>
     * El método instancia una cuenta de ejemplo, muestra su saldo, intenta 
     * realizar una retirada por la cantidad indicada y, finalmente, realiza 
     * un ingreso fijo de 695 unidades.
     * </p>
     * * @param cantidad Importe de tipo float que se intentará retirar de la cuenta.
     */
    public static void operativa_cuenta(float cantidad) {
        CCuenta cuenta1;
        double saldoActual;

        cuenta1 = new CCuenta("Antonio López", "1000-2365-85-1230456789", 2500, 0);
        saldoActual = cuenta1.estado();
        System.out.println("El saldo actual es " + saldoActual);

        try {
            cuenta1.retirar(cantidad);
            System.out.println("Retirada de " + cantidad + " realizada con éxito.");
        } catch (Exception e) {
            System.out.print("Fallo al retirar: " + e.getMessage());
        }

        try {
            System.out.println("Ingreso en cuenta");
            cuenta1.ingresar(695);
            System.out.println("Saldo tras ingreso: " + cuenta1.estado());
        } catch (Exception e) {
            System.out.print("Fallo al ingresar: " + e.getMessage());
        }
    }
}
