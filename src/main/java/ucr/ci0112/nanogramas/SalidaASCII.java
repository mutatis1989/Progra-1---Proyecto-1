package ucr.ci0112.nanogramas;

import java.util.List;
//Importa la clase List de Java.util para usar listas. Esta clase se utiliza para manejar colecciones de datos.

public class SalidaASCII {
//Abre la clase SalidaASCII para meter funciones que imprimen en consola.
//Esta clase es pública para que otras clases puedan acceder a sus métodos.
  public static void imprimir(
//Abre un método público y estático llamado imprimir. Utiliza "void" porque no devuelve ningún valor.
    char[][] matrix,
//Este es el primer parámetro del método, una matriz 2D de caracteres llamada matrix.
    List<List<Integer>> pf,
//Este es el segundo parámetro del método, una lista de listas de enteros llamada pf (pistas fila).
    List<List<Integer>> pc) {
//Este es el tercer parámetro del método, una lista de listas de enteros llamada pc (pistas columna).
    int m = matrix.length;
//Este es el número de filas en la matriz.
    int n = matrix[0].length;
//Este es el número de columnas en la matriz (asumiendo que todas las filas tienen la misma longitud).  
  
    int maxFila = 0;
//Variable para almacenar la longitud máxima de las pistas de fila.
    for (var filaP: pf) maxFila = Math.max(maxFila, filaP.size());
//Este ciclo recorre cada lista de pistas en pf y actualiza maxFila con la longitud máxima encontrada. Math.max(a, b) devuelve el mayor de a y b.
    int maxCol = 0;
//Variable para almacenar la longitud máxima de las pistas de columna. El valor es 0 porque aún no se ha calculado.
    for (var colP: pc) maxCol = Math.max(maxCol, colP.size());
//Este ciclo recorre cada lista de pistas en pc y actualiza maxCol con la longitud máxima encontrada.

int maxValor = 0;
for (var filaP: pf) for (int v: filaP) maxValor = Math.max(maxValor, v);
//Este es un ciclo anidado (un for dentro de otro for) que recorre cada lista de pistas en pf.
//Para cada valor entero v en la lista de pistas, se actualiza maxValor con el valor máximo encontrado.
for (var colP: pc) for (int v: colP) maxValor = Math.max(maxValor, v);
//Este es otro ciclo anidado que hace lo mismo pero para las listas de pistas en pc (las columnas).
int ancho = Math.max(1, Integer.toString(maxValor).length());
//Aquí se calcula el ancho necesario para imprimir los números de las pistas de manera alineada.
String blanco = " ".repeat(ancho);
//Esta línea crea una cadena de espacios en blanco con la longitud igual al ancho calculado. El ancho se calculó para que los números se impriman alineados.
String formato = "%" + ancho + "d";
//Esta línea crea una cadena de formato para imprimir enteros con el ancho calculado. Se diferencia de String blanco porque esta se usa para formatear números.

    for (int r = 0; r < maxCol; r++) {
//Ahora se imprime la parte superior con pistas para cada columna. La condición del ciclo es que si r es menor que maxCol, se sigue ejecutando.
      for (int c = 0; c < maxFila; c++) {
//No obstante, antes de imprimir las pistas de columna, se imprimen espacios en blanco para alinear con las pistas de fila.
        System.out.print(blanco);
//Este ciclo imprime la cadena de espacios en blanco (blanco) maxFila veces para alinear con las pistas de fila.
        if (c < maxFila - 1) System.out.print(" ");
//Si no es la última iteración del ciclo (es decir, si c (donde c es la columna) es menor que maxFila - 1), se imprime 
      
    }
    System.out.print("  ");
//un espacio adicional para separar las columnas de pistas.  

//Después de imprimir los espacios en blanco, se imprime una nueva línea para separar las pistas de fila de las pistas de columna.
      for (int j = 0; j < n; j++) {
//Este ciclo recorre cada columna (j) de la matriz, donde si j es menor que n, se sigue ejecutando. N equivale al número de columnas.
        List<Integer> colP = pc.get(j);
//colP es la lista de pistas para la columna j, obtenida de la lista pc. El get(j) obtiene la j-ésima lista de pistas.
        int s = colP.size();
//s es la longitud de la lista de pistas para la columna j.
        int idx = r - (maxCol - s);
//Aquí idx se define como la diferencia entre r (la actual iteración del ciclo externo) y (maxCol - s).
//Esto se hace para alinear las pistas de columna con la parte superior de la matriz.
        if (idx < 0) {
//Si idx es menor que 0, significa que no hay pista para esta posición (porque la lista de pistas es más corta que maxCol).
          System.out.print(blanco);
//En este caso, se imprime la cadena de espacios en blanco (blanco) para mantener la alineación.
        } else {
          System.out.printf(formato, colP.get(idx));
//De lo contrario, se imprime el valor de la pista en la posición idx de la lista colP usando el formato definido anteriormente.
        }
        if (j < n - 1) System.out.print(" ");
//Si no es la última columna (es decir, si j es menor que n - 1), se imprime un espacio adicional para separar las pistas de columna.
      }
      System.out.println();
//Se imprime una nueva línea después de imprimir todas las pistas de columna para la fila r actual.
    }
    for (int i = 0; i < m; i++) {
//Aquí, para cada fila i de la matriz (donde i es menor que m), se imprime la fila junto con sus pistas de fila.
      List<Integer> filaP = pf.get(i);
//filaP es la lista de pistas para la fila i, obtenido de la lista pf. El get(i) obtiene la i-ésima lista de pistas.
      int s = filaP.size();
//s es la longitud de la lista de pistas para la fila i.

      for (int c = 0; c < maxFila; c++){
//Este for recorre cada posición c desde 0 hasta maxFila (el número máximo de pistas de fila).
        int idx = c - (maxFila - s);
//Aquí idx se define como la diferencia entre c (la actual iteración del ciclo) y (maxFila - s).
        if (idx < 0){
//Si idx es menor que 0, significa que no hay pista para esta posición (porque la lista de pistas es más corta que maxFila).
          System.out.print(blanco);
//En este caso, se imprime la cadena de espacios en blanco (blanco) para mantener la alineación.
        } else {
//Caso contrario, se imprime el valor de la pista en la posición idx de la lista filaP usando el formato definido anteriormente.
          System.out.printf(formato, filaP.get(idx));
        }
        if (c < maxFila - 1) System.out.print(" ");
//Si no es la última iteración del ciclo (es decir, si c es menor que maxFila - 1), se imprime un espacio adicional para separar las pistas de fila.
      }
        System.out.print("  ");
//Después de imprimir las pistas de fila, se imprime un espacio adicional para separar las pistas de la matriz.
        for (int j = 0; j < n; j++) {
//Este for recorre cada columna j de la matriz (donde j es menor que n).
          System.out.print(matrix[i][j]);
//Se imprime el carácter en la posición (i, j) de la matriz.
          if (j < n - 1) System.out.print(" ");
//Si no es la última columna (es decir, si j es menor que n - 1), se imprime un espacio adicional para separar los caracteres en la fila.
        }
        System.out.println();
    }
}
}
