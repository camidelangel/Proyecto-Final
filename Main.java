package ProyectoIntegrador;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int TOTAL_PRODUCTOS = 10000;

        Producto[] arregloProductos = new Producto[TOTAL_PRODUCTOS];

        TablaHash tablaHash = new TablaHash();

        boolean datosCargados = false;
        int opcion = 0;

        do {
            // Menu principal
            System.out.println("\n=== MINI-BUSCADOR DE PRODUCTOS ===");
            System.out.println("1. Cargar 10,000 productos de prueba");
            System.out.println("2. Ver los primeros 15 productos (para ver codigos de ejemplo)");
            System.out.println("3. Buscar producto (Duelo de Velocidad)");
            System.out.println("4. Ver estadisticas de la Tabla Hash");
            System.out.println("5. Salir");
            System.out.print("Elige una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    // Reinicia la tabla hash antes de cargar los productos
                    tablaHash = new TablaHash();

                    int codigoGenerado = 0;

                    // Genera los 10,000 productos
                    for (int i = 0; i < TOTAL_PRODUCTOS; i++) {

                        // Genera codigos crecientes y ordenados
                        // con saltos variables para provocar colisiones
                        codigoGenerado += (i % 5) + 1;

                        Producto p = new Producto(
                                codigoGenerado,
                                "Producto #" + (i + 1),
                                15.0 + (i * 0.25)
                        );

                        // Guarda el producto en el arreglo
                        arregloProductos[i] = p;

                        // Inserta el producto en la tabla hash
                        tablaHash.insertar(p);
                    }

                    datosCargados = true;

                    System.out.println("Se cargaron 10,000 productos correctamente!");
                    System.out.println("Ultimo codigo generado: " + codigoGenerado);

                    break;

                case 2:

                    // Comprueba si los productos ya fueron cargados
                    if (!datosCargados) {
                        System.out.println("Primero carga los datos (Opcion 1).");
                        break;
                    }

                    System.out.println("\n--- PRIMEROS 15 PRODUCTOS ---");

                    // Muestra los primeros 15 productos
                    for (int i = 0; i < 15; i++) {
                        System.out.println(arregloProductos[i]);
                    }

                    break;

                case 3:

                    // Comprueba si los productos ya fueron cargados
                    if (!datosCargados) {
                        System.out.println("Primero carga los datos (Opcion 1).");
                        break;
                    }

                    System.out.print("Ingresa el codigo a buscar (ej. 30000 o 99999): ");

                    int buscarCod = sc.nextInt();
                    sc.nextLine();

                    // --- 1. BUSQUEDA SECUENCIAL ---

                    // Registra el tiempo inicial
                    long inicioSec = System.nanoTime();
                    // Ejecuta la busqueda secuencial
                    Producto resSec = busquedaSecuencial(arregloProductos, buscarCod);
                    // Registra el tiempo final
                    long finSec = System.nanoTime();
                    // Calcula el tiempo transcurrido
                    long tiempoSec = finSec - inicioSec;

//Se agregaron tres mediciones de tiempo utilizando System.nanoTime().
//Su función es medir cuánto tarda cada método en encontrar el producto.
//- inicioBin y inicioHash registran el tiempo inicial.
//- finBin y finHash registran el tiempo final.
//- La resta calcula el tiempo transcurrido en nanosegundos.
//Se conserva la medición de búsqueda secuencial que ya estaba programada en el código base.
//
//De esta manera se pueden comparar los tres métodos con el mismo código de producto.
                    // --- 2. BUSQUEDA BINARIA ---

                    // Registra el tiempo inicial
                    long inicioBin = System.nanoTime();
                    // Ejecuta la busqueda binaria
                    Producto resBin = busquedaBinaria(arregloProductos, buscarCod);
                    // Registra el tiempo final
                    long finBin = System.nanoTime();
                    // Calcula el tiempo transcurrido
                    long tiempoBin = finBin - inicioBin;


                    // --- 3. BUSQUEDA POR TABLA HASH ---

                    // Registra el tiempo inicial
                    long inicioHash = System.nanoTime();
                    // Ejecuta la busqueda en la tabla hash
                    Producto resHash = tablaHash.buscar(buscarCod);
                    // Registra el tiempo final
                    long finHash = System.nanoTime();
                    // Calcula el tiempo transcurrido
                    long tiempoHash = finHash - inicioHash;


                    // Muestra los resultados del duelo
                    System.out.println("\n--- RESULTADOS DEL DUELO ---");

                    if (resSec != null) {
                        System.out.println("Encontrado: " + resSec);
                        System.out.println("Indice inicial en Tabla Hash: ["
                                + tablaHash.funcionHash(buscarCod) + "]");
                    } else {
                        System.out.println("Producto NO encontrado.");
                    }

                    System.out.println("Tiempo Secuencial: " + tiempoSec + " ns");
                    System.out.println("Tiempo Binaria   : " + tiempoBin + " ns");
                    System.out.println("Tiempo Tabla Hash: " + tiempoHash + " ns");

                    break;

                case 4:

                    // Muestra las estadisticas de la tabla hash
                    System.out.println("\n--- ESTADISTICAS TABLA HASH ---");

                    System.out.println("Tamano del arreglo (TAM) : "
                            + tablaHash.getTam());

                    System.out.println("Productos guardados      : "
                            + tablaHash.getTotalElementos());

                    System.out.println("Colisiones ocurridas     : "
                            + tablaHash.getTotalColisiones());

                    break;

                case 5:

                    // Finaliza el programa
                    System.out.println("Saliendo del sistema...");

                    break;

                default:

                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 5);

        sc.close();
    }


    // TODO 4: Implementa la busqueda secuencial
    //Su función es recorrer el arreglo desde la primera posición hasta la última.
    //- Comienza en la posición cero.
    //- Compara el código de cada producto.
    //- Si encuentra coincidencia, devuelve el producto.
    //- Si termina el recorrido y no lo encuentra, devuelve null.
    public static Producto busquedaSecuencial(Producto[] arr, int codigo) {

        // Recorre el arreglo desde el inicio hasta el final
        for (int i = 0; i < arr.length; i++) {

            // Compara el codigo del producto con el codigo buscado
            if (arr[i].getCodigo() == codigo) {

                // Regresa el producto cuando lo encuentra
                return arr[i];
            }
        }

        // Regresa null si no encuentra el producto
        return null;
    }


    // TODO 5: Implementa la busqueda binaria
    //Estas indican los límites de la parte del arreglo donde se realizará la búsqueda.
    public static Producto busquedaBinaria(Producto[] arr, int codigo) {

        // Establece los limites iniciales de busqueda
        int inicio = 0;
        int fin = arr.length - 1;

        // Continua mientras existan posiciones por revisar
        while (inicio <= fin) {

            // Calcula la posicion central del arreglo
            //Calcula la posición central del arreglo.
            //La búsqueda compara el código que se quiere encontrar con el código de la posición central:
            //- Si son iguales, devuelve el producto.
            //- Si el código buscado es menor, continúa en la mitad izquierda.
            //- Si es mayor, continúa en la mitad derecha.
            //El proceso se repite hasta encontrar el producto o hasta que ya no existan posiciones por revisar.
            int medio = (inicio + fin) / 2;

            // Compara el codigo de la posicion central
            if (arr[medio].getCodigo() == codigo) {

                // Regresa el producto si encuentra coincidencia
                return arr[medio];

            } else if (codigo < arr[medio].getCodigo()) {

                // Busca en la mitad izquierda
                fin = medio - 1;

            } else {

                // Busca en la mitad derecha
                inicio = medio + 1;
            }
        }

        // Regresa null si no encuentra el producto
        return null;
    }
}
