package ucr.ci0112.nanogramas;

import java.util.Scanner;
//Esto importa la clase Scanner de Java.util para leer la entrada.

public class Main {
//Esta es la clase Main que contiene el método main (punto de entrada del programa). Es pública para que Java pueda acceder a ella.
    public static void main (String[] args){
//Este es el método main que se ejecuta al iniciar el programa. Es público para que Java acceda.
//Es estático porque no necesita una instancia de Main para ejecutarse, y recibe un arreglo de Strings (args) como parámetro.
      Scanner in = new Scanner(System.in);
//Esto crea una instancia de Scanner llamada "in" que lee desde la entrada estándar (System.in).
      PixelArt pa1 = PixelArt.leer(in);
//Esto llama al método estático leer de la clase PixelArt (en PixelArt.java) y le pasa el Scanner "in" como parámetro.
//El resultado (una instancia de PixelArt) se asigna a la variable pa1.
      pa1.imprimirEcho();
//Esto llama al método imprimirEcho de la instancia pa1 para imprimir la matriz en el formato solicitado.
      in.close();
//Esto cierra el Scanner para liberar recursos.
    }
  
}
