package ProyectoIntegrador;
public class TablaHash {

    // Tamano primo mayor a 10,000 para que quepan todos
    // los productos con espacio libre.
    // Para la defensa en clase se puede cambiar a 10007.
    private final int TAM = 15013;

    private Producto[] tabla;
    private int totalElementos;
    private int totalColisiones;

    // Constructor de la tabla hash
    public TablaHash() {
        tabla = new Producto[TAM];
        totalElementos = 0;
        totalColisiones = 0;
    }

    // TODO 1: Calcula el indice usando la funcion modulo
    //Su función es calcular la posición inicial donde se almacenará o buscará un producto.
    //- Math.abs(codigo) obtiene el valor absoluto del código.
    //- % TAM obtiene el residuo de la división entre el código y el tamaño de la tabla.
    //- El resultado indica el índice donde comienza la búsqueda.
    public int funcionHash(int codigo) {
        return Math.abs(codigo) % TAM;
    }

    // TODO 2: Inserta un producto mediante exploracion lineal
    public void insertar(Producto p) {

        // Verifica si la tabla esta llena
        if (totalElementos >= TAM) {
            System.out.println("Error: La tabla hash esta llena.");
            return;
        }

        // Calcula la posicion inicial del producto
       // Calcula la posición inicial donde se intentará guardar el producto.
        int indice = funcionHash(p.getCodigo());

        // Busca una posicion vacia avanzando por la tabla
        //Su función es implementar la exploración lineal:
        //- Comprueba si la posición está ocupada.
        //- Si está ocupada, aumenta el contador de colisiones.
        //- Avanza a la siguiente posición.
        //- Cuando encuentra un espacio vacío, guarda el producto.
        while (tabla[indice] != null) {
            // Cuenta una colision cuando la posicion esta ocupada
            totalColisiones++;

            // Avanza a la siguiente posicion de forma circular
            indice = (indice + 1) % TAM;
        }
        //Almacena el producto y aumenta el contador de elementos.
        // Guarda el producto en la primera posicion vacia
        tabla[indice] = p;

        // Aumenta el total de productos almacenados
        totalElementos++;
    }

    // TODO 3: Busca un producto mediante exploracion lineal
    public Producto buscar(int codigo) {
//Calcula la posición inicial y crea un contador para controlar los recorridos.
        // Calcula el indice inicial de busqueda
        int indice = funcionHash(codigo);

        // Contador para evitar ciclos infinitos
        int intentos = 0;

        // Recorre la tabla mientras existan posiciones ocupadas
        // y no se haya recorrido toda la tabla

        //Permite recorrer la tabla mientras haya elementos y no se haya recorrido toda su capacidad.
        while (tabla[indice] != null && intentos < TAM) {

            // Comprueba si el codigo coincide
            //Si encuentra el producto, lo devuelve. Si no coincide, continúa avanzando.
            //
            //Si termina el recorrido sin encontrarlo, devuelve null.
            //
            //El contador intentos evita que la búsqueda se quede ejecutándose indefinidamente.
            if (tabla[indice].getCodigo() == codigo) {
                return tabla[indice];
            }

            // Avanza a la siguiente posicion de forma circular
            indice = (indice + 1) % TAM;

            // Aumenta el contador de intentos
            intentos++;
        }

        // Regresa null si el producto no existe
        return null;
    }

    // Regresa el tamano de la tabla
    public int getTam() {
        return TAM;
    }

    // Regresa la cantidad de productos almacenados
    public int getTotalElementos() {
        return totalElementos;
    }

    // Regresa la cantidad de colisiones
    public int getTotalColisiones() {
        return totalColisiones;
    }
}
