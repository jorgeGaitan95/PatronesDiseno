package com.patterns.creational.factorymethod.logistica;

/**
 * Clase abstracta que define el patrón Factory Method para la logística
 */
public abstract class Logistica {

    /**
     * Método abstracto que debe ser implementado por las subclases
     * para crear el tipo específico de transporte
     * 
     * @return Una instancia de Transporte
     */
    protected abstract Transporte crearTransporte();

    /**
     * Método concreto que utiliza el Factory Method
     * para planificar y ejecutar la entrega
     */
    public void planificarEntrega() {
        Transporte transporte = crearTransporte();
        transporte.entregar();
    }
}
