public class Arbol {

    private final Nodo raiz;

    public Arbol(String nombreRaiz) {
        raiz = new Nodo(nombreRaiz);
    }

    public Nodo getRaiz() {
        return raiz;
    }

    public Nodo buscar(Nodo nodo, String nombre) {

        if (nodo == null) {
            return null;
        }

        if (nodo.getNombre().equalsIgnoreCase(nombre)) {
            return nodo;
        }

        for (Nodo hijo : nodo.getHijos()) {

            Nodo encontrado = buscar(hijo, nombre);

            if (encontrado != null) {
                return encontrado;
            }
        }

        return null;
    }

    public void agregarCarpeta(String padre, String nueva) {

        Nodo nodoPadre = buscar(raiz, padre);

        if (nodoPadre == null) {
            System.out.println("No se encontro la carpeta padre.");
            return;
        }

        nodoPadre.agregarHijo(new Nodo(nueva));

        System.out.println("Carpeta agregada correctamente.");
    }

    public void mostrar(Nodo nodo, int nivel) {

        for (int i = 0; i < nivel; i++) {
            System.out.print("   ");
        }

        System.out.println("- " + nodo.getNombre());

        for (Nodo hijo : nodo.getHijos()) {
            mostrar(hijo, nivel + 1);
        }
    }

    public int contarCarpetas(Nodo nodo) {

        int total = 1;

        for (Nodo hijo : nodo.getHijos()) {
            total += contarCarpetas(hijo);
        }

        return total;
    }

    public int contarFinales(Nodo nodo) {

        if (nodo.getHijos().isEmpty()) {
            return 1;
        }

        int total = 0;

        for (Nodo hijo : nodo.getHijos()) {
            total += contarFinales(hijo);
        }

        return total;
    }
}