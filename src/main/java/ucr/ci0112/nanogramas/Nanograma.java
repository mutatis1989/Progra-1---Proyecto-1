package ucr.ci0112.nanogramas;

import java.util.ArrayList;
import java.util.List;

public class Nanograma {
//Abre la clase nanograma para meter funciones que calculan las pistas.

  static List<Integer> contarx(char[] linea) {
//Abre un método que pertenece a la clase (eso quiere decir el static) y no a un objeto en particular.
//List<Integer> es el tipo de dato que devuelve el método, en este caso una lista de enteros.
//contarx es el nombre que se le dio al método, y char[] linea es el parámetro que recibe, en este caso es un arreglo de caraceteres llamado línea.

    List<Integer> listado = new ArrayList<>();
    int contador = 0;
//res es una variable que contendrá un la lista (el arreglo) de enteros que resulte de la ejecución del método.
//newArrayList<>() crea una nueva lista vacía que incluirá las longitudes de las rachas de "x" que se encuentren en la línea.
//Contador es una variable que se usa para contar la cantidad de "x" consecutivas mientras se recorre la línea

    for (int k = 0; k < linea.length; k++) {
//Este es un ciclo que recorre cada posición del arreglo línea, desde la primera (índice 0) hasta la última (índice linea.length - 1).
      if (linea[k] == 'x'){
        contador++;
//Si el carácter en la posición k es una "x", se incrementa el contador en 1.
      } else {
        if (contador > 0) {
            listado.add(contador);
            contador = 0;
//Caso contrario, si el caracter no es una 'x' (es decir, es un '.'), se verifica si el contador es mayor que 0.
//Si es así, significa que finalizó una racha de "x", por lo que se agrega el valor del contador a la lista y se reinicia el contador a 0.
      }
    }
    }
   if (contador > 0) {
    listado.add(contador);
   }
//Si la línea terminó con "x", se agrega al contador a la lista.

   if (listado.isEmpty()) {
    listado.add(0);
   }
//Si no se encontraron "x" en la línea, es decir, todo fue ".", se agrega un 0 a la lista para indicar que no hay "x".

  return listado;
//Finalmente, el método devuelve la lista de enteros que representan las longitudes de "x" que se encontraron en la lista.
  }
static List<List<Integer>> pistasFila(char[][] matrix) {
  List<List<Integer>> pf = new ArrayList<>();
  for (int i = 0; i < matrix.length; i++) {
    pf.add(contarx(matrix[i]));
  }
  return pf;
}
static List<List<Integer>> pistasColumna(char[][] matrix) {
  int m = matrix.length;
  int n = matrix[0].length;
  List<List<Integer>> pc = new ArrayList<>();

  for (int j = 0; j < n; j++) {
    char[] col = new char[m];
    for (int i = 0; i < m; i++) {
      col[i] = matrix[i][j];
    }
    pc.add(contarx(col));
  }
  return pc;
}
}


