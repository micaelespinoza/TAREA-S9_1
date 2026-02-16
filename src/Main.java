public class Main {

    public static void main(String[] args) {

        ArbolGeneral arbol = new ArbolGeneral("Raiz", 3);

        Nodo a = new Nodo("A", 3);
        Nodo b = new Nodo("B", 3);
        Nodo c = new Nodo("C", 3);

        arbol.raiz.agregarHijo(a);
        arbol.raiz.agregarHijo(b);
        arbol.raiz.agregarHijo(c);

        a.agregarHijo(new Nodo("A1", 2));
        a.agregarHijo(new Nodo("A2", 2));

        b.agregarHijo(new Nodo("B1", 2));

        c.agregarHijo(new Nodo("C1", 2));
        c.agregarHijo(new Nodo("C2", 2));

        System.out.println("Recorrido a lo ancho:");
        arbol.recorridoAmplitud();

        System.out.println("\n\nRecorrido en profundidad (Preorden):");
        arbol.preOrden(arbol.raiz);
    }
}