public class Nodo {
    String valor;
    Nodo[] hijos;
    int cantidadHijos;

    public Nodo(String valor, int maxHijos) {
        this.valor = valor;
        hijos = new Nodo[maxHijos];
        cantidadHijos = 0;
    }

    public void agregarHijo(Nodo hijo) {
        if (cantidadHijos < hijos.length) {
            hijos[cantidadHijos] = hijo;
            cantidadHijos++;
        } else {
            System.out.println("Máximo de hijos alcanzado en " + valor);
        }
    }
}