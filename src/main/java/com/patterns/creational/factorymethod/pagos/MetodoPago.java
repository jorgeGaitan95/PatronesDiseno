package com.patterns.creational.factorymethod.pagos;

/**
 * Interfaz que define el contrato para los métodos de pago
 */
public interface MetodoPago {

    /**
     * Método para procesar un pago
     * 
     * @param monto El monto a procesar
     */
    void procesarPago(double monto);
}
