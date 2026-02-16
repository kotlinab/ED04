package cuentas;

/**
 * Clase que representa una cuenta bancaria y permite realizar operaciones básicas 
 * como ingresos, retiros y consulta de saldo.
 * * @author Tu Nombre o Nombre de la Empresa
 * @version 1.0
 */
public class CCuenta {

    /** Nombre del titular de la cuenta */
    private String nombre;
    /** Código identificador de la cuenta bancaria */
    private String cuenta;
    /** Saldo actual disponible en la cuenta */
    private double saldo;
    /** Tipo de interés aplicado a la cuenta */
    private double tipoInteres;

    /**
     * Constructor por defecto sin parámetros.
     */
    public CCuenta() {
    }

    /**
     * Constructor con parámetros para inicializar todos los atributos de la cuenta.
     * * @param nom  Nombre del titular.
     * @param cue  Número de cuenta.
     * @param sal  Saldo inicial de la cuenta.
     * @param tipo Tipo de interés de la cuenta.
     */
    public CCuenta(String nom, String cue, double sal, double tipo) {
        this.nombre = nom;
        this.cuenta = cue;
        this.saldo = sal;
        this.tipoInteres = tipo;
    }

    /**
     * Devuelve el estado actual del saldo de la cuenta.
     * * @return El saldo disponible en formato double.
     */
    public double estado() {
        return getSaldo();
    }

    /**
     * Realiza un ingreso de dinero en la cuenta bancaria.
     * * @param cantidad La cantidad de dinero a ingresar.
     * @throws Exception Si la cantidad es negativa.
     */
    public void ingresar(double cantidad) throws Exception {
        if (cantidad < 0)
            throw new Exception("No se puede ingresar una cantidad negativa");
        setSaldo(getSaldo() + cantidad);
    }

    /**
     * Realiza una retirada de dinero de la cuenta bancaria.
     * * @param cantidad La cantidad de dinero a retirar.
     * @throws Exception Si la cantidad es menor o igual a cero, o si no hay saldo suficiente.
     */
    public void retirar(double cantidad) throws Exception {
        if (cantidad <= 0)
            throw new Exception("No se puede retirar una cantidad negativa");
        if (estado() < cantidad)
            throw new Exception("No hay suficiente saldo");
        setSaldo(getSaldo() - cantidad);
    }

    // --- MÉTODOS GETTERS Y SETTERS ---

    /** @return El nombre del titular */
    public String getNombre() { return nombre; }
    /** @param nombre El nombre a establecer */
    public void setNombre(String nombre) { this.nombre = nombre; }

    /** @return El número de cuenta */
    public String getCuenta() { return cuenta; }
    /** @param cuenta El número de cuenta a establecer */
    public void setCuenta(String cuenta) { this.cuenta = cuenta; }

    /** @return El saldo actual */
    public double getSaldo() { return saldo; }
    /** @param saldo El nuevo saldo a establecer */
    public void setSaldo(double saldo) { this.saldo = saldo; }

    /** @return El tipo de interés */
    public double getTipoInteres() { return tipoInteres; }
    /** @param tipoInteres El interés a establecer */
    public void setTipoInteres(double tipoInteres) { this.tipoInteres = tipoInteres; }
}