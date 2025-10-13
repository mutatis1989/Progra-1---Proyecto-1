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
//Listado es la variable que contendrá la lista de enteros que se generará.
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
//Esto apertura un método que recibe una matriz de caracteres (arreglo 2D) y devuelve una lista de listas de enteros.
//Cada lista interna contiene las lognitudes de las rachas de "x" en cada fila de la mariz.
  List<List<Integer>> pf = new ArrayList<>();
//pf es la variable que contendrá la lista de listas de enteros que se generará (pistas fila)
  for (int i = 0; i < matrix.length; i++) {
//Este ciclo recorre cada fila de la matriz. Si la matriz tiene m filas, el ciclo va de 0 a m-1.
    pf.add(contarx(matrix[i]));
//Para cada fila (matrix[i]), se llama al método contarx para obtener la lista de longitudes de "x" en esa fila.
//El resultado (una lista de enteros) se agrega a la lista pf.
  }
  return pf;
//El método devuelve la lista de listas pf que contiene las pistas para cada fila de la matriz.
}
static List<List<Integer>> pistasColumna(char[][] matrix) {
//Esto apertura un método que recibe una matriz de caracteres (arreglo 2D) y devuelve una lista de listas de enteros.
//Cada lista interna contiene las lognitudes de las rachas de "x" en cada columna de la mariz.
  int m = matrix.length;
//m es la cantidad de filas en la matriz
  int n = matrix[0].length;
//n es la cantidad de columnas en la matriz
  List<List<Integer>> pc = new ArrayList<>();
//pc es la variable que contendrá la lista de listas de enteros que se generará (pistas columna)
  for (int j = 0; j < n; j++) {
//Este ciclo recorre cada columna de la matriz. Si la matriz tiene n columnas, el ciclo va de 0 a n-1.
    char[] col = new char[m];
//col es el arreglo que contendrá los caracteres de la columna j actual.
    for (int i = 0; i < m; i++) {
//Este ciclo recorre cada fila de la matriz para extraer el carácter en la columna j.
      col[i] = matrix[i][j];
//Se asigna el carácter en la fila i y columna j de la matriz al arreglo col en la posición i.
    }
    pc.add(contarx(col));
//Después de llenar el arreglo col con los caracteres de la columna j, se llama al método contarx para obtener la lista de longitudes de "x" en esa columna.
//El resultado (una lista de enteros) se agrega a la lista pc.
  }
  return pc;
//El método devuelve la lista de listas pc que contiene las pistas para cada columna de la matriz.
}
}


