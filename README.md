# Llanquihue Tour App - Semana 7

## Descripción del Proyecto
Esta solución extiende la jerarquía de clases de la agencia de turismo aplicando principios avanzados de Programación Orientada a Objetos, específicamente **Polimorfismo** y **Colecciones Genéricas**. Se incorporó un gestor que administra dinámicamente los servicios mediante listas estructuradas.

## Implementación de esta Semana
* **Colección Polimórfica:** Creación de una lista "List<ServicioTuristico>" para almacenar cualquier subclase de la jerarquía de forma dinámica.
* **Sobrescritura de Métodos @Override:** Redefinición del método "mostrarInformacion()" en cada subclase para desplegar atributos específicos.
* **Estructura de Paquetes:** Organización limpia del código en las capas model, data y ui.

## Instrucciones de Compilación y Ejecución
1. Clonar el repositorio.
2. Abrir el proyecto en tu IDE preferido (IntelliJ IDEA / NetBeans).
3. Asegurarse de tener configurado el JDK 11 o superior.
4. Ejecutar la clase "Main.java" ubicada en el paquete ui.