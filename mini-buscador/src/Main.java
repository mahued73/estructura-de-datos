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
                    tablaHash = new TablaHash();
                    int codigoGenerado = 0;
                    for (int i = 0; i < TOTAL_PRODUCTOS; i++) {
                        // Codigos crecientes para la binaria y saltos variables para la tabla hash.
                        codigoGenerado += (i % 5) + 1;
                        Producto p = new Producto(codigoGenerado, "Producto #" + (i + 1), 15.0 + (i * 0.25));
                        arregloProductos[i] = p;
                        tablaHash.insertar(p);
                    }
                    datosCargados = true;
                    System.out.println("Se cargaron 10,000 productos correctamente!");
                    System.out.println("Ultimo codigo generado: " + codigoGenerado);
                    break;
                case 2:
                    if (!datosCargados) {
                        System.out.println("Primero carga los datos (Opcion 1).");
                        break;
                    }
                    System.out.println("\n--- PRIMEROS 15 PRODUCTOS ---");
                    for (int i = 0; i < 15; i++) {
                        System.out.println(arregloProductos[i]);
                    }
                    break;
                case 3:
                    if (!datosCargados) {
                        System.out.println("Primero carga los datos (Opcion 1).");
                        break;
                    }
                    System.out.print("Ingresa el codigo a buscar (ej. 30000 o 99999): ");
                    int buscarCod = sc.nextInt();
                    sc.nextLine();

                    // 1. Busqueda secuencial (ejemplo del maestro).
                    long inicioSec = System.nanoTime();
                    Producto resSec = busquedaSecuencial(arregloProductos, buscarCod);
                    long finSec = System.nanoTime();
                    long tiempoSec = finSec - inicioSec;

                    // Medir la busqueda binaria.
                    long inicioBin = System.nanoTime();
                    Producto resBin = busquedaBinaria(arregloProductos, buscarCod);
                    long finBin = System.nanoTime();
                    long tiempoBin = finBin - inicioBin;

                    // Medir la busqueda por tabla hash.
                    long inicioHash = System.nanoTime();
                    Producto resHash = tablaHash.buscar(buscarCod);
                    long finHash = System.nanoTime();
                    long tiempoHash = finHash - inicioHash;

                    System.out.println("\n--- RESULTADOS DEL DUELO ---");
                    if (resSec != null) {
                        System.out.println("Encontrado: " + resSec);
                        System.out.println("Indice inicial en Tabla Hash: [" + tablaHash.funcionHash(buscarCod) + "]");
                    } else {
                        System.out.println("Producto NO encontrado.");
                    }
                    System.out.println("Tiempo Secuencial: " + tiempoSec + " ns");
                    System.out.println("Tiempo Binaria: " + tiempoBin + " ns");
                    System.out.println("Tiempo Tabla Hash: " + tiempoHash + " ns");
                    break;
                case 4:
                    System.out.println("\n--- ESTADISTICAS TABLA HASH ---");
                    System.out.println("Tamano del arreglo (TAM): " + tablaHash.getTam());
                    System.out.println("Productos guardados: " + tablaHash.getTotalElementos());
                    System.out.println("Colisiones ocurridas: " + tablaHash.getTotalColisiones());
                    break;
                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 5);
        sc.close();
    }

    public static Producto busquedaSecuencial(Producto[] arr, int codigo) {
        // Recorrer el arreglo desde el primer producto.
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].getCodigo() == codigo) {
                return arr[i];
            }
        }
        return null;
    }

    public static Producto busquedaBinaria(Producto[] arr, int codigo) {
        // Descartar la mitad que no puede contener el codigo.
        int inicio = 0;
        int fin = arr.length - 1;
        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            int codigoMedio = arr[medio].getCodigo();
            if (codigoMedio == codigo) {
                return arr[medio];
            }
            if (codigoMedio < codigo) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return null;
    }
}
