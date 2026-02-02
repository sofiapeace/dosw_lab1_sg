# Laboratorio 1 DOSW - Carrera de commits

## Integrantes

- Gina Sofia Garcia Zapata
- Juan Diego Patino Munoz

## Solucion a los retos (git & github)

### Preparacion del repositorio

### Reto uno
![Captura del Reto 1](imagenes/reto1sol.png)
Para este reto debiamos imprimir un saludo de bienvenidada con los nombres de nosotros, la edad, el correo y el semestre, una de las condiciones era usar lambda.

### Reto dos
![Captura del Reto 2](imagenes/reto2sol.png)
Este reto simula una **carrera de commits en Git** donde dos estudiantes trabajan en **ramas paralelas** partiendo de una misma rama `feature`. El Estudiante A inicia renombrando el archivo a `CarreraParalela.java` y subiendo un commit base; luego ambos crean sus carriles de trabajo. En cada carril se implementan funciones usando **expresiones lambda en Java** para calcular valores sobre listas de números (máximo, mínimo y cantidad de elementos), realizando merges frecuentes al `feature` y resolviendo **conflictos de merge** cuando ambos crean funciones con el mismo nombre. A lo largo de varias vueltas se agregan validaciones con **if ternario** para determinar si el número mayor es múltiplo o divisor de 2 y si la cantidad de datos es par o impar. La meta final es unificar todo en una sola función que, dado dos listados de números, retorne un objeto con los resultados completos por lista, dejando evidencia del trabajo colaborativo mediante el historial de commits con `git log --oneline`.

### Reto tres
![Captura del Reto 3](imagenes/reto3sol.png)
Este reto simula un **eco misterioso** en el que dos estudiantes trabajan desde una misma rama `feature` pero en **subramas paralelas**, aplicando distintas formas de manipular cadenas en Java. El Estudiante A implementa en su carril un método usando **StringBuilder** que recibe un mensaje y lo repite tres veces separado por espacios, mientras que el Estudiante B desarrolla en su carril un método usando **StringBuffer** que invierte el mensaje recibido. Luego, ambos crean una **función con el mismo nombre** que combina ambas transformaciones (repetir e invertir), lo que genera un **conflicto de merge** que debe resolverse correctamente. El reto exige además el **uso de expresiones lambda** para invocar la función y **Streams (`stream()`)** para procesar las repeticiones, reforzando el trabajo colaborativo con Git y el manejo de diferentes enfoques para el tratamiento de cadenas.

### Reto cuatro
![Captura del Reto 4](imagenes/reto4sol.png)
El Reto #4 simula la búsqueda de un tesoro donde dos estudiantes deben combinar información almacenada en un **HashMap** y un **Hashtable** trabajando de forma colaborativa con Git. Cada estudiante implementa en su rama un método para almacenar pares clave-valor, manejando llaves duplicadas y luego creando un método común para combinar ambos mapas, priorizando los valores del Hashtable en caso de conflicto. Durante el desarrollo se realizan merges y se resuelven conflictos, y al final se unifica todo en una sola función que, usando **Streams, lambdas y `Collectors.toMap()`**, combine los mapas, convierta las claves a mayúsculas y muestre el resultado ordenado ascendentemente, dejando evidencia del proceso en el historial de commits.

### Reto cinco

### Reto seis

## Peguntas teoricas

