package com.patterns.creational.factorymethod.pagos;

/**
 * Clase concreta que implementa el pago con PayPal
 */
public class PagoPayPal implements MetodoPago {

    @Override
    public void procesarPago(double monto) {
        System.out.println("Procesando pago de $" + monto + " con PayPal.");
        System.out.println("Redirigiendo a PayPal...");
        System.out.println("Pago procesado exitosamente.");
    }
}
