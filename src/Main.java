public class Main {
    public static void main(String[] args) {
        BinarySearchTree<Integer> arbol = new BinarySearchTree<>();

        System.out.println("===== INSERCIÓN =====");
        int[] valores = {50, 30, 70, 20, 40, 60, 80};
        for (int v : valores) {
            System.out.println("Insertando: " + v);
            arbol.insert(v);
        }

        System.out.println("\n===== RECORRIDOS =====");
        System.out.print("Inorden: ");
        arbol.transversal("inorden");

        System.out.print("Preorden: ");
        arbol.transversal("preorden");

        System.out.print("Postorden: ");
        arbol.transversal("postorden");

        System.out.println("\n===== BÚSQUEDA =====");
        int buscar = 40;
        System.out.println("Buscando " + buscar + ": " + arbol.search(buscar));

        buscar = 90;
        System.out.println("Buscando " + buscar + ": " + arbol.search(buscar));

        System.out.println("\n===== ELIMINACIÓN =====");

        System.out.println("Eliminando hoja (20)...");
        arbol.remove(20);
        arbol.transversal("inorden");

        System.out.println("Eliminando nodo con un hijo (30)...");
        arbol.remove(30);
        arbol.transversal("inorden");

        System.out.println("Eliminando nodo con dos hijos (50)...");
        arbol.remove(50);
        arbol.transversal("inorden");

        System.out.println("\n===== FINAL =====");
        System.out.print("Árbol resultante (inorden): ");
        arbol.transversal("inorden");
    }
}
