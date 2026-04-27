
public class Node<T> { // Clase genérica para el nodo de la lista enlazada

    public T value; // Valor almacenado en el nodo
    public Node<T> next; // Referencia al siguiente nodo en la lista

    public Node(T value) { // Constructor que inicializa el nodo con un valor dado
        this.value = value; // Asignamos el valor al nodo
        this.next = null; // Inicializamos la referencia al siguiente nodo como null
    }
}
