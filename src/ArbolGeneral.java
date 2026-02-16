import java.util.LinkedList;
import java.util.Queue;

public class ArbolGeneral {

    Nodo raiz;

    public ArbolGeneral(String valorRaiz, int maxHijos) {
        raiz = new Nodo(valorRaiz, maxHijos);
    }

    // ==========================
    // RECORRIDO A LO ANCHO (BFS)
    // ==========================
    public void recorridoAmplitud() {
        if (raiz == null) return;

        Queue<Nodo> cola = new LinkedList<>();
        cola.add(raiz);

        while (!cola.isEmpty()) {
            Nodo actual = cola.poll();
            System.out.print(actual.valor + " ");

            for (int i = 0; i < actual.cantidadHijos; i++) {
                cola.add(actual.hijos[i]);
            }
        }
    }

    // ==================================
    // RECORRIDO EN PROFUNDIDAD (PREORDEN)
    // ==================================
    public void preOrden(Nodo nodo) {
        if (nodo == null) return;

        System.out.print(nodo.valor + " ");

        for (int i = 0; i < nodo.cantidadHijos; i++) {
            preOrden(nodo.hijos[i]);
        }
    }
}