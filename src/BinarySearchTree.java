public class BinarySearchTree<T extends Comparable<T>> {
    private NodoArbolBinario<T> raiz;


    public BinarySearchTree() {
        this.raiz = null;
    }

    public void insert(T value) {
        raiz = insertRec(raiz, value);
    }

    private NodoArbolBinario<T> insertRec(NodoArbolBinario<T> nodo, T value) {
        if (nodo == null) {
            return new NodoArbolBinario<>(value, null, null);
        }
        if (value.compareTo(nodo.getData()) < 0) {
            nodo.setIzquierdo(insertRec(nodo.getIzquierdo(), value));
        } else if (value.compareTo(nodo.getData()) > 0) {
            nodo.setDerecho(insertRec(nodo.getDerecho(), value));
        }
        return nodo;

    }

    public NodoArbolBinario<T> search(T value) {
        return searchRec(raiz, value);
    }

    private NodoArbolBinario<T> searchRec(NodoArbolBinario<T> nodo, T value) {
        if (nodo == null || nodo.getData().equals(value)) {
            return nodo;
        }
        if (value.compareTo(nodo.getData()) < 0) {
            return searchRec(nodo.getIzquierdo(), value);
        } else {
            return searchRec(nodo.getDerecho(), value);
        }
    }

    public void remove(T value) {
        raiz = removeRec(raiz, value);
    }

    private NodoArbolBinario<T> removeRec(NodoArbolBinario<T> nodo, T value) {
        if (nodo == null) return null;

        if (value.compareTo(nodo.getData()) < 0) {
            nodo.setIzquierdo(removeRec(nodo.getIzquierdo(), value));
        } else if (value.compareTo(nodo.getData()) > 0) {
            nodo.setDerecho(removeRec(nodo.getDerecho(), value));
        } else {

            if (nodo.getIzquierdo() == null) {
                return nodo.getDerecho();
            } else if (nodo.getDerecho() == null) {
                return nodo.getIzquierdo();
            }

            nodo.setData(minValue(nodo.getDerecho()));
            nodo.setDerecho(removeRec(nodo.getDerecho(), nodo.getData()));
        }
        return nodo;
    }

    private T minValue(NodoArbolBinario<T> nodo) {
        T min = nodo.getData();
        while (nodo.getIzquierdo() != null) {
            min = nodo.getIzquierdo().getData();
            nodo = nodo.getIzquierdo();
        }
        return min;
    }

    public void transversal(String format) {
        switch (format.toLowerCase()) {
            case "inorden":
                inOrden(raiz);
                break;
            case "preorden":
                preOrden(raiz);
                break;
            case "postorden":
                postOrden(raiz);
                break;
            default:
                System.out.println("Formato no válido. Usa: inorden, preorden o postorden.");
        }
        System.out.println();
    }

    private void inOrden(NodoArbolBinario<T> nodo) {
        if (nodo != null) {
            inOrden(nodo.getIzquierdo());
            System.out.print(nodo.getData() + " ");
            inOrden(nodo.getDerecho());
        }
    }

    private void preOrden(NodoArbolBinario<T> nodo) {
        if (nodo != null) {
            System.out.print(nodo.getData() + " ");
            preOrden(nodo.getIzquierdo());
            preOrden(nodo.getDerecho());
        }
    }

    private void postOrden(NodoArbolBinario<T> nodo) {
        if (nodo != null) {
            postOrden(nodo.getIzquierdo());
            postOrden(nodo.getDerecho());
            System.out.print(nodo.getData() + " ");
        }
    }
}
