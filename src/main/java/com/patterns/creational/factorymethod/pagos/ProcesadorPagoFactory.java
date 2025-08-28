package com.patterns.creational.factorymethod.pagos;

/**
 * Fábrica para crear instancias de métodos de pago
 */
public class ProcesadorPagoFactory {

    /**
     * Método estático que crea la instancia correcta del método de pago
     * basado en el tipo especificado
     * 
     * @param tipo El tipo de método de pago
     * @return Una instancia de MetodoPago
     * @throws IllegalArgumentException si el tipo no es válido
     */
    public static MetodoPago crearMetodoPago(String tipo) {
        return switch (tipo.toUpperCase()) {
            case "TARJETA" -> new PagoTarjetaCredito();
            case "PAYPAL" -> new PagoPayPal();
            case "TRANSFERENCIA" -> new PagoTransferencia();
            default -> throw new IllegalArgumentException("Tipo de pago no válido: " + tipo);
        };
    }
}
