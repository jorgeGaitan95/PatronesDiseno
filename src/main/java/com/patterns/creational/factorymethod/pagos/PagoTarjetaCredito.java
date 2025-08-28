package com.patterns.creational.factorymethod.pagos;

/**
 * Clase concreta que implementa el pago con tarjeta de crédito
 */
public class PagoTarjetaCredito implements MetodoPago {

    @Override
    public void procesarPago(double monto) {
        System.out.println("Procesando pago de $" + monto + " con tarjeta de crédito.");
        System.out.println("Verificando límite de crédito...");
        System.out.println("Pago procesado exitosamente.");
    }
}
