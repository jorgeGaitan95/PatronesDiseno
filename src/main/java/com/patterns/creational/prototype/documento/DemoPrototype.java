package com.patterns.creational.prototype.documento;

/**
 * Clase demo para demostrar el patrón Prototype con Documento
 */
public class DemoPrototype {

    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN DEL PATRÓN PROTOTYPE CON DOCUMENTO ===\n");

        try {
            // Crear un documento original
            System.out.println("1. Creando documento original...");
            Documento documentoOriginal = new Documento(
                    "Patrones de Diseño",
                    "Los patrones de diseño son soluciones reutilizables para problemas comunes en el desarrollo de software.");

            System.out.println("Documento original:");
            System.out.println(documentoOriginal);
            System.out.println();

            // Clonar el documento para crear una copia
            System.out.println("2. Clonando el documento...");
            Documento documentoClonado = documentoOriginal.clone();

            System.out.println("Documento clonado (antes de modificar):");
            System.out.println(documentoClonado);
            System.out.println();

            // Verificar que son instancias separadas
            System.out.println("3. Verificando que son instancias separadas:");
            System.out.println("¿Son el mismo objeto? " + (documentoOriginal == documentoClonado));
            System.out.println("¿Tienen el mismo contenido? " +
                    (documentoOriginal.getTitle().equals(documentoClonado.getTitle()) &&
                            documentoOriginal.getText().equals(documentoClonado.getText())));
            System.out.println();

            // Modificar el título y texto de la copia
            System.out.println("4. Modificando el documento clonado...");
            documentoClonado.setTitle("Patrones de Diseño - Versión Modificada");
            documentoClonado.setText(
                    "Los patrones de diseño son soluciones reutilizables para problemas comunes en el desarrollo de software. Esta es una versión modificada del documento original.");

            System.out.println("Documento clonado (después de modificar):");
            System.out.println(documentoClonado);
            System.out.println();

            // Mostrar el documento original para verificar que no fue afectado
            System.out.println("5. Verificando que el documento original no fue afectado:");
            System.out.println("Documento original (después de modificar la copia):");
            System.out.println(documentoOriginal);
            System.out.println();

            // Verificar que ahora tienen contenido diferente
            System.out.println("6. Verificando diferencias finales:");
            System.out.println("¿Tienen el mismo título? " +
                    documentoOriginal.getTitle().equals(documentoClonado.getTitle()));
            System.out.println("¿Tienen el mismo texto? " +
                    documentoOriginal.getText().equals(documentoClonado.getText()));
            System.out.println();

            // Crear múltiples clones
            System.out.println("7. Creando múltiples clones...");
            Documento clone1 = documentoOriginal.clone();
            Documento clone2 = documentoOriginal.clone();
            Documento clone3 = documentoOriginal.clone();

            System.out.println("Clone 1: " + clone1);
            System.out.println("Clone 2: " + clone2);
            System.out.println("Clone 3: " + clone3);
            System.out.println();

            // Modificar cada clone de manera diferente
            clone1.setTitle("Documento para Marketing");
            clone1.setText("Contenido específico para el departamento de marketing.");

            clone2.setTitle("Documento para Desarrollo");
            clone2.setText("Contenido técnico para el equipo de desarrollo.");

            clone3.setTitle("Documento para QA");
            clone3.setText("Contenido para el equipo de control de calidad.");

            System.out.println("8. Clones modificados:");
            System.out.println("Clone 1 (Marketing): " + clone1);
            System.out.println("Clone 2 (Desarrollo): " + clone2);
            System.out.println("Clone 3 (QA): " + clone3);
            System.out.println();

        } catch (CloneNotSupportedException e) {
            System.out.println("Error durante la clonación: " + e.getMessage());
        }

        System.out.println("=== FIN DE LA DEMOSTRACIÓN ===");
    }
}
