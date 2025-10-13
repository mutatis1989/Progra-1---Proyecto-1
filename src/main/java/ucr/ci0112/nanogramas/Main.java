package ucr.ci0112.nanogramas;

import java.util.Scanner;
//Esto importa la clase Scanner de Java.util para leer la entrada.

public class Main {
//Esta es la clase Main que contiene el método main (punto de entrada del programa). Es pública para que Java pueda acceder a ella.
    public static void main (String[] args){
//Este es el método main que se ejecuta al iniciar el programa. Es público para que Java acceda.
//Es estático porque no necesita una instancia de Main para ejecutarse, y recibe un arreglo de Strings (args) como parámetro.

//A partir de aquí vienen los argumentos que definen el output

      boolean salidaASCII = true;
//Esto define una variable booleana llamada salidaASCII y la inicializa en true.
      boolean mostrarSolucion = true;
//Esto define una variable booleana llamada mostrarSolucion y la inicializa en true.



//Este String lo que hace es definir la ruta del archivo SVG que se va a generar. Si no se proporciona una ruta, el valor será null.
//Además, el int tamCelda define el tamaño de cada celda en el archivo SVG, con un valor por defecto de 24.
String svgPath = null;
int tamCelda = 24;


//Este for recorre cada argumento en el arreglo args con la intención de configurar las opciones del programa según los argumentos proporcionados.
//Este arreglo args contiene los argumentos que se pasan al programa desde la línea de comandos.
for (int k = 0; k < args.length; k++) {
  String a = args[k];
  if ("-h".equals(a)) mostrarSolucion = false;  // ocultar solución
  if ("-v".equals(a)) mostrarSolucion = true;   // forzar mostrar solución
  if ("-so".equals(a)) salidaASCII = true;      // salida ASCII
  if ("-svg".equals(a)) {
 //Dependiendo del valor, imprime un mensaje de error y termina el programa si los argumentos son insuficientes.
    if (k + 2 >= args.length) {
      System.err.println("Uso: -svg <archivo.svg> <tam_celda>");
      return;
    }
//Aquí se asignan los valores a svgPath y tamCelda basándose en los siguientes argumentos en el arreglo args.
    svgPath = args[++k];
    tamCelda = Integer.parseInt(args[++k]);
    salidaASCII = false; // si hay SVG, apagamos ASCII
  
}
}
//Esto quiere decir que por cada String a en el arreglo args, si a es igual a -h, entonces mostrarSolucion se pone en false.

      Scanner in = new Scanner(System.in);
//Esto crea una instancia de Scanner llamada "in" que lee desde la entrada estándar (System.in).
      PixelArt pa1 = PixelArt.leer(in);
//Esto llama al método estático leer de la clase PixelArt (en PixelArt.java) y le pasa el Scanner "in" como parámetro.
//El resultado (una instancia de PixelArt) se asigna a la variable pa1.

      char[][] g = pa1.getMatrix();
//Esto llamada a GetMatrix de la instancia pa1 para obtener la matriz de caracteres que representa el nanograma.
      var pf = Nanograma.pistasFila(g);
//Esto llama al método pistasFila de la clase Nanograma (en Nanograma.java) y le pasa la matriz g como parámetro.
      var pc = Nanograma.pistasColumna(g);
//Esto llama al método pistasColumna de la clase Nanograma (en Nanograma.java) y le pasa la matriz g como parámetro.

      char[][] vista = g;
//Esto define una variable llamada vista y la inicializa con la matriz g (la solución completa del nanograma).
      if (!mostrarSolucion) {
//Si mostrarSolucion es false (es decir, si se pasó el argumento -h), entonces se crea una matriz vista que oculta la solución.
      int m = g.length, n = g[0].length;
//m es el número de filas de g y n es el número de columnas de g.
      vista = new char[m][n];
//Se crea una nueva matriz vista con las mismas dimensiones que g.
      for (int i = 0; i < m; i++)
//Por cada fila i de la matriz, cuando i sea menor que m (número de filas), entonces i se incrementa en 1.
            for (int j = 0; j < n; j++)
//Por cada columna j de la matriz, cuando j sea menor que n (número de columnas), entonces j se incrementa en 1.
                  vista[i][j] = '.';
//Cada posición de la matriz vista se llena con un '.', ocultando así la solución del nanograma.
      }
      if (salidaASCII) {
//Por otra parte, si salidaASCII es true (lo cual es por defecto), entonces se imprime la matriz en formato ASCII.
      System.out.println();
//Esto imprime una línea en blanco para separar la salida.
      SalidaASCII.imprimir(vista, pf, pc);
//Esto llama al método imprimir de la clase SalidaASCII (en SalidaASCII.java) y le pasa la matriz vista, 
//las pistas de fila pf y las pistas de columna pc como parámetros.
      } 
      if (svgPath != null) {
      SalidaSVG.imprimir(svgPath, tamCelda, vista, pf, pc);
      }

      in.close();
//Esto cierra el Scanner para liberar recursos.

    }
  
}


