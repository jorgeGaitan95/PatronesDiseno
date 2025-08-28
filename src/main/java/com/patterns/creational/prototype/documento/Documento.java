package com.patterns.creational.prototype.documento;

/**
 * Clase Documento que implementa el patrón Prototype
 */
public class Documento implements Cloneable {

    private String title;
    private String text;

    /**
     * Constructor para inicializar los atributos
     * 
     * @param title El título del documento
     * @param text  El contenido del documento
     */
    public Documento(String title, String text) {
        this.title = title;
        this.text = text;
    }

    /**
     * Método para obtener el título
     * 
     * @return El título del documento
     */
    public String getTitle() {
        return title;
    }

    /**
     * Método para establecer el título
     * 
     * @param title El nuevo título
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Método para obtener el texto
     * 
     * @return El contenido del documento
     */
    public String getText() {
        return text;
    }

    /**
     * Método para establecer el texto
     * 
     * @param text El nuevo contenido
     */
    public void setText(String text) {
        this.text = text;
    }

    /**
     * Sobrescribe el método clone() para hacerlo público
     * 
     * @return Una copia del documento
     * @throws CloneNotSupportedException si la clonación no es soportada
     */
    @Override
    public Documento clone() throws CloneNotSupportedException {
        return (Documento) super.clone();
    }

    /**
     * Método toString para mostrar el contenido del documento
     * 
     * @return Representación en String del documento
     */
    @Override
    public String toString() {
        return "Documento{" +
                "title='" + title + '\'' +
                ", text='" + text + '\'' +
                ", hashCode=" + System.identityHashCode(this) +
                '}';
    }
}
