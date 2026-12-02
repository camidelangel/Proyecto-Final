# Mini-Buscador de Productos con Duelo de Búsquedas en Java

## Descripción del proyecto

Este proyecto consiste en desarrollar un mini-buscador de productos utilizando el lenguaje de programación Java. 
Su propósito es aplicar los conocimientos sobre tablas hash y exploración lineal, comparando su funcionamiento y velocidad con la búsqueda secuencial y 
la búsqueda binaria.

El programa permite cargar 10,000 productos, buscar productos mediante diferentes métodos y consultar las estadísticas de la tabla hash.

## Tecnologías utilizadas

- Lenguaje de programación: Java.
- Entorno de ejecución: Consola.
- Arreglos tradicionales: `Producto[]`.
- Estructura de datos: Tabla Hash.
- Método de resolución de colisiones: Exploración Lineal.
- Medición de tiempo: `System.nanoTime()`.

## Estructura del proyecto

El proyecto está compuesto por tres archivos:

### 1. Producto.java

Contiene la clase Producto, encargada de almacenar la información de cada producto.

Atributos:
- codigo: identificador del producto.
- nombre: nombre del producto.
- precio: precio del producto.

También contiene el constructor, los métodos getters y el método `toString()` para mostrar los datos.

### 2. TablaHash.java

Contiene la implementación de la tabla hash mediante un arreglo tradicional de tipo `Producto[]`.

Métodos principales:

- `funcionHash()`: calcula el índice utilizando el valor absoluto del código y el módulo del tamaño de la tabla.
- `insertar()`: almacena los productos mediante exploración lineal.
- `buscar()`: localiza un producto recorriendo la tabla mediante exploración lineal.
- `getTam()`: devuelve el tamaño de la tabla.
- `getTotalElementos()`: devuelve la cantidad de productos almacenados.
- `getTotalColisiones()`: devuelve el total de colisiones.

El tamaño inicial de la tabla es de 15013 posiciones.

### 3. Main.java

Contiene el método principal y el menú de opciones del programa.

Implementa las siguientes operaciones:

- Cargar 10,000 productos de prueba.
- Mostrar los primeros 15 productos.
- Buscar productos mediante los tres métodos.
- Comparar los tiempos de búsqueda.
- Mostrar las estadísticas de la tabla hash.
- Salir del programa.

También contiene los métodos de búsqueda secuencial y búsqueda binaria.

## Métodos de búsqueda utilizados

### Búsqueda secuencial

Recorre el arreglo desde la primera posición hasta encontrar el código solicitado o terminar de revisar todos los elementos.

### Búsqueda binaria

Divide el arreglo ordenado en mitades para reducir el espacio de búsqueda hasta encontrar el producto.

### Búsqueda mediante Tabla Hash

Calcula una posición inicial mediante la función hash. Si la posición está ocupada, utiliza exploración lineal para encontrar un espacio disponible o localizar el producto.

## Funcionamiento del programa

1. Ejecutar el archivo `Main.java`.
2. Seleccionar la opción 1 para cargar los 10,000 productos.
3. Seleccionar la opción 2 para visualizar los primeros 15 productos.
4. Seleccionar la opción 3 e introducir el código del producto que se desea buscar.
5. Observar los tiempos de búsqueda secuencial, binaria y tabla hash.
6. Seleccionar la opción 4 para consultar las estadísticas de la tabla hash.
7. Seleccionar la opción 5 para salir.

## Prueba de colisiones

Para observar cómo cambia el comportamiento de la tabla hash, se debe modificar la constante `TAM` en el archivo `TablaHash.java`.

Valor inicial:

`private final int TAM = 15013;`

Valor para la prueba:

`private final int TAM = 10007;`

Después de modificar el tamaño, se debe ejecutar nuevamente el programa y cargar los productos para comparar las colisiones y los tiempos obtenidos.

## Restricciones del proyecto

- Utilizar arreglos tradicionales de tipo `Producto[]`.
- Implementar exploración lineal.
- No utilizar `HashMap`.
- No utilizar `Hashtable`.
- No utilizar librerías de búsqueda integradas.

## Datos

Camila Amor Del Angel Cervantes 

Estructura de datos 
