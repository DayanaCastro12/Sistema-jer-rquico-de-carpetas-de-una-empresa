import java.util.ArrayList;

public class Nodo {

    private final String nombre;
    private final ArrayList<Nodo> hijos;

    public Nodo(String nombre) {
        this.nombre = nombre;
        hijos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Nodo> getHijos() {
        return hijos;
    }

    public void agregarHijo(Nodo hijo) {
        hijos.add(hijo);
    }
}