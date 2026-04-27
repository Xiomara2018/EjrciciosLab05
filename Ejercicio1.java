
public class Ejercicio1 {

    public static <T> boolean buscarElemento(ListLinked<T> lista, T valor) {
        Node<T> actual = lista.first;  // Empezamos desde el primer nodo
        while (actual != null) {
            if (actual.value.equals(valor)) {  // Si encontramos el valor, retornamos true
                return true;
            }
            actual = actual.next;
        }
        return false; // Si llegamos al final de la lista sin encontrar el valor, retornamos false
    }

    public static void main(String[] args) {
        // Creamos la lista y agregamos elementos
        ListLinked<String> lista = new ListLinked<>(); 
        lista.insertFirst("Java");
        lista.insertFirst("Python");
        lista.insertFirst("C++");

        System.out.println("--- EJERCICIO 1 ---");
        // Debería imprimir true
        System.out.println("¿Está 'Java' en la lista? " + buscarElemento(lista, "Java"));
        // Debería imprimir false
        System.out.println("¿Está 'C' en la lista? " + buscarElemento(lista, "C"));
    }
}
