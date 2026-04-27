
public class ListLinked<T> { // Clase genérica para la lista enlazada

    public Node<T> first; //   Referencia al primer nodo de la lista

    public ListLinked() { // Constructor que inicializa la lista vacía
        first = null;
    }

    public boolean isEmptyList() {// Método para verificar si la lista está vacía
        return first == null;
    }

    public void insertFirst(T x) { // Método para insertar un nuevo nodo al inicio de la lista
        Node<T> newNode = new Node<>(x);// Creamos un nuevo nodo con el valor dado
        newNode.next = first;
        first = newNode;
    }

    // Método para poder imprimir la lista en los Ejercicios
    public void print() {
        Node<T> actual = first;// Empezamos desde el primer nodo
        while (actual != null) {
            System.out.print("[" + actual.value + "] -> ");
            actual = actual.next;
        }
        System.out.println("null");
    }
}
