# Editorial de Libros

Este proyecto fue realizado en **Java** en **IntelliJ IDEA** como parte de una actividad académica de **Programación Orientada a Objetos**.

La finalidad principal del trabajo fue **aplicar los tres tipos de polimorfismo vistos en clase**:

- **Polimorfismo paramétrico**
- **Polimorfismo por sobrecarga**
- **Polimorfismo por subtipo o inclusión**

Además, el ejercicio también permitió reforzar temas como **herencia, encapsulamiento, enumeraciones y diagramas de clases**.

## Descripción del proyecto

El programa representa una editorial que maneja diferentes tipos de publicaciones.  
Para esto se creó una clase base llamada `Publicacion`, de la cual heredan las clases:

- `Libro`
- `Disco`
- `Video`

También se agregó una enumeración llamada `Idioma` para manejar los idiomas de los videos:

- `ESPANOL`
- `INGLES`
- `PORTUGUES`

El sistema solicita los datos al usuario por consola y luego muestra la información registrada.

## Diagrama de clases

Antes de realizar el código, se elaboró el **diagrama de clases** del sistema, en el cual se definieron:

- la clase base `Publicacion`
- las clases derivadas `Libro`, `Disco` y `Video`
- la relación de herencia entre las clases
- la enumeración `Idioma`
- los atributos, constructores, getters, setters y métodos `toString()`

El diagrama fue importante porque permitió organizar mejor la estructura del programa antes de implementarlo en Java.
