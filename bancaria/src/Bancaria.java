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
 * //ATRIBUTOS
 * public class Bancaria {
 * private double saldo;
 * //GETTER Y SETTERS
 * /// S  A L D O
 * public double getSaldo() {
 * return saldo;
 * }
 * public void setSaldo(double saldo) {
 * this.saldo = saldo;
 * }
 * //CONSTRUCTORES
 * public Bancaria(double saldo) {
 * this.saldo = saldo;
 * }
 * //FUNCIONES
 * public double ingresarDinero(double dinero) {
 * this.saldo = this.saldo + dinero;
 * return this.saldo;
 * }
 * public double retirarDinero(double dinero) {
 * this.saldo = this.saldo - dinero;
 * return this.saldo;
 * }
 * }
 */
//
//
//
//
//___P E D R O :_______________________________________________________________________________________________________

public class Bancaria {
    /// 1. ESCRIBO EL ATRIBUTO
    //ATRIBUTOS
    private double saldo;

    /// 2. GENERO GETTERS Y SETTERS --> BOTON R / GENERATE / GETS+SETS
    //GETTERS Y SETTERS
    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /// 3. GENERO CONSTRUCTOR --> " / " / CONSTRUCTOR
    //CONSTRUCTORS
    public Bancaria() {
        this.saldo = 0;
    }

    // FUNCIONES

    /// No podemos poner return this.saldo + dinero, xq asi lo calcula pero no lo actualiza en la memoria
    /// tenemos que poner thissaldo = thissaldo+dinero
    /// porque le decimos coge esta caja y mete la info anterior mas la añadida actual
    /// this.saldo = [.A T R I B U T O.]
    ///
    public double ingresarDinero(double dinero) {
        this.saldo = this.saldo + dinero; ///primero lo calculo y almaceno
        return this.saldo;                  ///luego devuelvo el saldo almacenado
    }

    /// PASO 5
    /**
     * No se puede quedar la cuenta en negativo
     * Si se intenta retirar mas dinero del displible resuelve -1
     * @param dinero
     * @return
     *
     * */
    /// --> regreso a Program -->
    public double retirarDinero(double dinero) {
        if (this.saldo - dinero > 0) { //OPERACION = GUARDAR UN VALOR
            this.saldo = this.saldo - dinero; //ASIGNACION = MODIFICA UN VALOR

        return this.saldo;
    }else {
            return -1;
            // -1 es un VALOR que no puede recoger mi cuenta bancaria, asi que si le mando algo imposible
            //_________me va a devolver -1 como respuesta provisional 'ERROR'
        }
    }
}