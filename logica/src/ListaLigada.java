package src;
public class ListaLigada {
    private Nodo cabeza;

    public ListaLigada() {
        cabeza = null;
    }

    // 🔹 Agregar al final
    public void agregar(NotaMusical nota) {
        Nodo nuevo = new Nodo(nota);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
        }
    }

    // 🔹 Mostrar lista
    public void mostrar() {
        Nodo actual = cabeza;

        while (actual != null) {
            NotaMusical n = actual.getDato();
            System.out.println(n.getNota() + " - " + n.getFigura() + " - " + n.getOctava());
            actual = actual.getSiguiente();
        }
    }

    // 🔹 Eliminar por posición
    public void eliminar(int posicion) {
        if (cabeza == null) return;

        if (posicion == 0) {
            cabeza = cabeza.getSiguiente();
            return;
        }

        Nodo actual = cabeza;
        for (int i = 0; i < posicion - 1 && actual.getSiguiente() != null; i++) {
            actual = actual.getSiguiente();
        }

        if (actual.getSiguiente() != null) {
            actual.setSiguiente(actual.getSiguiente().getSiguiente());
        }
    }

    // 🔹 Obtener por posición
    public NotaMusical obtener(int posicion) {
        Nodo actual = cabeza;
        int contador = 0;

        while (actual != null) {
            if (contador == posicion) {
                return actual.getDato();
            }
            actual = actual.getSiguiente();
            contador++;
        }
        return null;
    }

    // 🔹 Modificar
    public void modificar(int posicion, NotaMusical nueva) {
        Nodo actual = cabeza;
        int contador = 0;

        while (actual != null) {
            if (contador == posicion) {
                actual.setDato(nueva);
                return;
            }
            actual = actual.getSiguiente();
            contador++;
        }
    }

    // 🔹 Reproducir melodía
    public void reproducir() {
        Nodo actual = cabeza;

        ReproductorAudioMIDI.iniciarMelodia();

        while (actual != null) {
            ReproductorAudioMIDI.reproducirNota(actual.getDato());
            actual = actual.getSiguiente();
        }

        ReproductorAudioMIDI.finalizarMelodia();
    }

    public Nodo getCabeza() {
        return cabeza;
    }
}
