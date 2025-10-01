import java.util.Scanner;

/**
 * Cuenta Bancaria
 * La cuenta de una persona tiene guardado el saldo.
 * Cuando creo una nueva cuenta este saldo comienza en 0.
 * Desde un menú el usuario podrá depositar una cantidad de dinero y
 * retirar dinero de la cuenta.
 * El banco no permite que la cuenta baje de 0€.
 * El banco también ha de mostrar desde el menú la información de la cuenta.
 * <p>
 * DATOS:
 * -Saldo
 * -Ingresos
 * -Retiradas
 * <p>
 * -Saldo > 0
 * Mostrar desde el menu info cuenta
 *
 *
 */
//MI INTENTO:

/**
 * public class Program {
 * public static void main(String[] args) {
 * System.out.println("Su saldo actual es: " + "Que desea hacer?");
 * Scanner sc = new Scanner(System.in);
 * double saldoTot = sc.nextDouble();
 * System.out.println("Su saldo actual es: " + saldoTot);
 * <p>
 * Bancaria bank = new Bancaria(saldoTot);
 * System.out.println("Su saldo actual es: " + saldoTot);
 * }
 * public static double calcularSaldo(char operator, double operando, double operando2) {
 * saldototal = 100;
 * if (operator == '+') {
 * saldototal = operando + operando2;
 * }
 * if (operator == '-') {
 * saldototal = operando - operando2;
 * }
 * return saldototal;
 * char operator ='+';
 * }
 * }
 */

//___P E D R O :_______________________________________________________________________________________________________

public class Program {
    /// PASO 2
    /// fuera del __ M A I N __
    final static int OP_INGRESA = 1, OP_RETIRA = 2, OP_SALDO = 3, OP_SALIR = 4;

    public static void main(String[] args) {

        /// PASO 3
        Bancaria cb = new Bancaria();


        /// PASO 1
        while (true) {
            System.out.println("Introduce tu acción");
            System.out.println("\t1. Ingresa");
            System.out.println("\t2. Retira");
            System.out.println("\t3. Saldo");
            System.out.println("\t4. Salir");

            Scanner sc = new Scanner(System.in);
            int opcionUsuario = sc.nextInt();
            double saldo = 0;
            /// PASO 4
            if (opcionUsuario == OP_INGRESA) {
                System.out.println("Ingresa el valor del ingreso");
                double ingreso = sc.nextDouble();
                cb.ingresarDinero(ingreso);

            }
            if (opcionUsuario == OP_RETIRA) {
                System.out.println("Ingresa el valor a retirar");
                double ingreso = sc.nextDouble();
                saldo = cb.retirarDinero(ingreso);
                if (saldo == -1) {
                    System.err.println("Saldo insuficiente");
                }
            }
            /// cambió a BANCARIA --->

            /// PASO 6
            if (opcionUsuario == OP_SALDO) {
                saldo = cb.getSaldo();
            }
            if (opcionUsuario == OP_SALIR) {
                System.out.println("Adios gracias por tu dinero");
                break;
            }
            System.out.println("Saldo actual: " + saldo);
        }


    }
}