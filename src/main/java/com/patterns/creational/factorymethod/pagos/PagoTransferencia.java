package com.patterns.creational.factorymethod.pagos;

/**
 * Clase concreta que implementa el pago por transferencia bancaria
 */
public class PagoTransferencia implements MetodoPago {

    @Override
    public void procesarPago(double monto) {
        System.out.println("Procesando pago de $" + monto + " por transferencia bancaria.");
        System.out.println("Solicitando datos bancarios...");
        System.out.println("Transferencia procesada exitosamente.");
    }
}
