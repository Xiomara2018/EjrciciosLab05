public class Ejercicio2 {

    public static <T> ListLinked<T> invertirLista(ListLinked<T> lista) {
        ListLinked<T> nuevaLista = new ListLinked<>();// Creamos una nueva lista vacía para almacenar los elementos invertidos
        Node<T> actual = lista.first;// Empezamos desde el primer nodo de la lista original
        
        while (actual != null) {// Recorremos la lista original
            nuevaLista.insertFirst(actual.value);// Insertamos cada elemento al inicio de la nueva lista, lo que invierte el orden
            actual = actual.next;// Avanzamos al siguiente nodo en la lista original
        }
        return nuevaLista;// Retornamos la nueva lista que contiene los elementos en orden invertido
    }

    public static void main(String[] args) {
        ListLinked<Integer> listaOriginal = new ListLinked<>();
        // Insertamos elementos. El orden final será 10 -> 20 -> 30
        listaOriginal.insertFirst(30);
        listaOriginal.insertFirst(20);
        listaOriginal.insertFirst(10);

        System.out.println("--- EJERCICIO 2 ---");
        System.out.println("Lista Original:");
        listaOriginal.print();

        ListLinked<Integer> listaInvertida = invertirLista(listaOriginal); // Invertimos la lista original
        
        System.out.println("\nLista Invertida:");
        listaInvertida.print(); 
    }
}