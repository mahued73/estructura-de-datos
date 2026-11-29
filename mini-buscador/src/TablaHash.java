public class TablaHash {
    // Tamano primo mayor a 10,000 para que quepan todos con espacio libre.
    // En la defensa en clase, cambialo a 10007 para observar las colisiones.
    private final int TAM = 15013;
    private Producto[] tabla;
    private int totalElementos;
    private int totalColisiones;

    public TablaHash() {
        tabla = new Producto[TAM];
        totalElementos = 0;
        totalColisiones = 0;
    }

    public int funcionHash(int codigo) {
        // Calcular el indice a partir del codigo.
        // Usar long permite obtener el valor absoluto de cualquier int.
        return (int) (Math.abs((long) codigo) % TAM);
    }

    public void insertar(Producto p) {
        if (totalElementos >= TAM) {
            System.out.println("Error: La tabla hash esta llena.");
            return;
        }

        // Insertar por exploracion lineal.
        int indice = funcionHash(p.getCodigo());
        while (tabla[indice] != null) {
            totalColisiones++;
            indice = (indice + 1) % TAM;
        }
        tabla[indice] = p;
        totalElementos++;
    }

    public Producto buscar(int codigo) {
        // Buscar por exploracion lineal, sin dar mas de una vuelta.
        int indice = funcionHash(codigo);
        int intentos = 0;
        while (tabla[indice] != null && intentos < TAM) {
            if (tabla[indice].getCodigo() == codigo) {
                return tabla[indice];
            }
            indice = (indice + 1) % TAM;
            intentos++;
        }
        return null;
    }

    public int getTam() {
        return TAM;
    }

    public int getTotalElementos() {
        return totalElementos;
    }

    public int getTotalColisiones() {
        return totalColisiones;
    }
}
