package com.patterns.creational.factorymethod.pagos;

/**
 * Clase demo para demostrar el patrón Factory Method con métodos de pago
 */
public class DemoFactoryPagos {

    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN DEL PATRÓN FACTORY METHOD CON MÉTODOS DE PAGO ===\n");

        double monto = 150.00;

        try {
            // Procesar pago con tarjeta de crédito
            System.out.println("1. Pago con Tarjeta de Crédito:");
            MetodoPago pagoTarjeta = ProcesadorPagoFactory.crearMetodoPago("TARJETA");
            pagoTarjeta.procesarPago(monto);
            System.out.println();

            // Procesar pago con PayPal
            System.out.println("2. Pago con PayPal:");
            MetodoPago pagoPayPal = ProcesadorPagoFactory.crearMetodoPago("PAYPAL");
            pagoPayPal.procesarPago(monto);
            System.out.println();

            // Procesar pago por transferencia
            System.out.println("3. Pago por Transferencia:");
            MetodoPago pagoTransferencia = ProcesadorPagoFactory.crearMetodoPago("TRANSFERENCIA");
            pagoTransferencia.procesarPago(monto);
            System.out.println();

            // Demostrar manejo de errores
            System.out.println("4. Intentando crear método de pago inválido:");
            try {
                MetodoPago pagoInvalido = ProcesadorPagoFactory.crearMetodoPago("INVALIDO");
                pagoInvalido.procesarPago(monto);
            } catch (IllegalArgumentException e) {
                System.out.println("Error capturado: " + e.getMessage());
            }
            System.out.println();

        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }

        System.out.println("=== FIN DE LA DEMOSTRACIÓN ===");
    }
}
