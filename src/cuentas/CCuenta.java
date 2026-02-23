/**
 * Clase que representa una cuenta bancaria.
 */

package cuentas;

public class CCuenta {

    private String nombre;
 /**
 * Nombre del titular de la cuenta.
 */
    private String cuenta;
    /**
 * Saldo disponible en la cuenta.
 */
    private double saldo;
    /**
 * Tipo de interés aplicado a la cuenta.
 */
    private double tipoInterés;

    public CCuenta() {
    }

    /**
 * Constructor de la clase CCuenta.
 * 
 * @param nom Nombre del titular
 * @param cue Número de cuenta
 * @param sal Saldo inicial
 * @param tipo Tipo de interés
 */
    
    public CCuenta(String nom, String cue, double sal, double tipo) {
        nombre = nom;
        cuenta = cue;
        saldo = sal;
        tipoInterés = tipo;
    }

    public void asignarNombre(String nom) {
        setNombre(nom);
    }

    public String obtenerNombre() {
        return getNombre();
    }

    public double estado() {
        return saldo;
    }
/**
 * Permite ingresar una cantidad de dinero en la cuenta.
 * 
 * @param cantidad Cantidad a ingresar
 * @throws Exception Si la cantidad es negativa
 */
    public void ingresar(double cantidad) throws Exception {
        if (cantidad < 0)
            throw new Exception("No se puede ingresar una cantidad negativa");
        saldo = saldo + cantidad;
    }

    public void retirar(double cantidad) throws Exception {
        if (cantidad <= 0)
            throw new Exception("No se puede retirar una cantidad negativa");
        if (estado() < cantidad)
            throw new Exception("No hay suficiente saldo");
        saldo = saldo - cantidad;
    }

    public String obtenerCuenta() {
        return cuenta;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getTipoInterés() {
        return tipoInterés;
    }

    public void setTipoInterés(double tipoInterés) {
        this.tipoInterés = tipoInterés;
    }
}