public class Ejercicio3 {

    public static <T> Node<T> insertarAlFinal(Node<T> head, T valor) {// Método para insertar un nuevo nodo al final de la cadena de nodos
        Node<T> nuevoNodo = new Node<>(valor);// Creamos un nuevo nodo con el valor dado
        if (head == null) {// Si la cadena está vacía, el nuevo nodo se convierte en el head
            return nuevoNodo;// Retornamos el nuevo nodo como el nuevo head de la cadena
        }
        
        Node<T> actual = head; // Empezamos desde el head de la cadena
        while (actual.next != null) {// Recorremos la cadena hasta llegar al último nodo (donde next es null)
            actual = actual.next;// Avanzamos al siguiente nodo
        }
        actual.next = nuevoNodo;// Una vez que llegamos al último nodo, asignamos el nuevo nodo como su siguiente
        return head;// Retornamos el head de la cadena, que no ha cambiado, pero ahora tiene el nuevo nodo al final
    }

    public static void main(String[] args) {
        System.out.println("--- EJERCICIO 3 ---");
        
        // Creamos una cadena de nodos : 1 -> 2 -> 3
        Node<Integer> head = new Node<>(1);
        head.next = new Node<>(2);
        head.next.next = new Node<>(3);

        // Insertamos el número 4 al final de la cadena
        head = insertarAlFinal(head, 4);

        // Recorremos la cadena de nodos para verificar que el 4 está al final
        System.out.println("Nodos en la cadena actualizada:");
        Node<Integer> actual = head;
        while (actual != null) {
            System.out.print(actual.value + " ");
            actual = actual.next;
        }

    }
}