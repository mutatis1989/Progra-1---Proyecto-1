package ucr.ci0112.nanogramas;
//Este es el espacio de nombres (namespace) de la clase (debe coincidir con la ruta de carpetas); permite compilar sin problemas.
import java.util.Scanner;
//Aquí se utiliza la clase Scanner de Java.util. Recordar que Scanner es un tool que lee cada línea de texto, incluyendo números, desde el input
public class PixelArt {
//Esta es mi clase a partir de la cual se crean instancias (lleva el mismo nombre que mi archivo .java); se hace pública porque necesito que Main y Nanograma puedan accederr a ella
  private int fila;
  private int columna;
//Tanto private int fila como columna son atributos de PixelArt. Se hacen privados para que no puedan ser modificados desde afuera de esta clase.
  private char [][] matrix;
//Esta es una matriz (dos dimensiones, x y) que lee carácteres (parto de que la entrada solo tendrá "." y "x" que leer)

  public PixelArt(int fila, int columna){
    this.fila = fila;
    this.columna = columna;
    this.matrix = new char [fila][columna];
  }
//Este es el constructor de PixelArt. Se le asignan los atributos de fila y columna y se crea la matriz. Esto se lee atributo = parámetro
//Parámetros son los valores que se le pasan a un método o constructor para invocarlo.

  public int getFila() { return fila; }
  public int getColumna() { return columna; }
  public char[][] getMatrix() { return matrix; }
//Estos son los métodos (getters) que permiten leer los atributos privados desde fuera de la clase PixelArt.

  public static PixelArt leer(Scanner in) {
    int m = in.nextInt();
// Esto va a leer la cantidad de filas.
    int n = in.nextInt();
// Esto va a leer la cantidad de columnas.
    PixelArt pa1 = new PixelArt(m, n);
//Esto va a crear una instancia de PixelArt que se llama pa1 con m filas y n columnas.
    for (int i =0; i < m; i++) {
//Este ciclo indica que la matriz inicia en la fila 0 y se repite hasta que i sea menor que m (donde m es la cantidad de filas que se definió arriba).
      for (int j =0; j < n; j++) {
//Este ciclo indica que la matriz inicia en la columna 0 y se repite hasta que j sea menor que n (donde n es la cantidad de columnas que se definió arriba).
        String token = in.next();
//Esto lee el próximo trozo (caracter que puede ser "." o "x") de la línea de entrada.
        pa1.matrix[i][j] = token.charAt(0);
//Esto convierte "x" o "." en un carácter y lo asigna a la posición i,j de la matriz.
      }
    }
    return pa1;
//Esto retorna la instancia de PixelArt que se creó (pa1) con la matriz llena, en la línea nro. 30.
  }
  
  public void imprimirEcho() {
//Este es el método que IMPRIME la matrix en el formato solicitado. Echo quiere decir que repite la entrada.
    System.out.println(fila + " " + columna);
//Esto imprime la primera línea con la cantidad de filas y columnas.
    System.out.println();
//Esto imprime una línea en blanco.
    for (int i = 0; i < fila; i++) {
//Este ciclo indica que la matriz inicia en fila 0 y se repite hasta que i sea menor que fila (donde fila es la cantidad de filas que se definió en la línea 6).
      StringBuilder sb = new StringBuilder();
//Esto crea un StringBuilder (sb) que permite construir una cadena de texto. Se usa para construir la línea que va a imprimir.
//StringBuilder es un constructor de cadenas de texto que hace lo mismo que la concatenación.
      for (int j = 0; j < columna; j++) {
//Este ciclo indica que la matrix inicia en columna 0 y se repite hasta que j sea menor que columna (donde columna es la cantidad de columnas que se definió en la línea 7).
        sb.append(matrix[i][j]);
//Esto agrega el carácter en la posición i;j de la matriz al StringBuilder (sb).
        if (j < columna - 1) {
//Esto verifica si j es menor que columna - 1 (para no agregar un espacio al final de la línea).
          sb.append(" ");
//Esto agrega un espacio al StringBuilder (sb) si j es menor que columna - 1.
        }
      }
      System.out.println(sb.toString());
//Esto imprime la línea construida en el StringBuilder (sb) como una cadena de texto.
    }
    }
  }