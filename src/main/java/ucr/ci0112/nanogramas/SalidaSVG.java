package ucr.ci0112.nanogramas;

import java.util.List;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;

//Se importan todas las librerías .io conforme a lo descrito en el video del profesor para crear archivos .svg
//FileWriter, BufferedWriter y IOException lo que hacen es crear el archivo, escribir en el archivo y manejar errores de entrada y salida respectivamente
//Util list se importa para manejar las listas de pistas


public class SalidaSVG {

// Método estático para imprimir el archivo SVG. Es público para que pueda ser llamado desde otras clases.

    public static void imprimir(
//Los parámetros que recibe el método son los que se indican a continuación:
        String path,                   // ruta del archivo de salida    
        int tam,                      // tamaño de cada celda (px)
        char[][] matrix,              // este viene de "vista" (respeta -h/-v)
        List<List<Integer>> pf,       // pistas Fila
        List<List<Integer>> pc        // pistas Columna
    ) {
        int m = matrix.length; //número de filas en la matriz
        int n = matrix[0].length; //número de columnas en la matriz

        //En este bloque se definen las dimensiones del SVG, los márgenes y las tipografías.
        int maxFila = 0;
        for (var filaP : pf) maxFila = Math.max(maxFila, filaP.size());
        int maxCol = 0;
        for (var colP : pc) maxCol = Math.max(maxCol, colP.size());
//Arriba se calcula el número máximo de pistas en filas y columnas para definir los márgenes necesarios.
    
        int gap = Math.max(6, tam / 2);       
//El gap es un espacio adicional para mejorar la estética, se asemeja al tamaño de la celda dividido entre 2, pero nunca menos de 6 píxeles.
        int leftMargin = maxFila * tam + gap; 
//Establece el margen izquierdo basado en el número máximo de pistas de fila.
        int topMargin  = maxCol  * tam + gap;
//Establece el margen superior basado en el número máximo de pistas de columna.

//A continuación se definen las dimensiones del SVG archivo.
        int width  = leftMargin + n * tam + gap;
        int height = topMargin  + m * tam + gap;

//fontClue definen los tamaños de las fuentes para la matriz y las pistas, respectivamente.
        int fontClue = Math.max(10, (int)Math.round(tam * 0.6));

//El uso del try catch lo que quiere decir es que intente ejecutar el bloque de código dentro del try y si ocurre una excepción, 
//se captura y maneja en el bloque catch.
//BufferedWriter se utiliza para escribir texto en un flujo de salida de manera eficiente.
//FileWriter se utiliza para escribir caracteres en un archivo.
        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
//W.write escribe el contenido en el archivo SVG.
            w.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
            w.write("<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"" + width +
                    "\" height=\"" + height + "\" viewBox=\"0 0 " + width + " " + height + "\">\n");

       
            w.write("<rect x=\"0\" y=\"0\" width=\"" + width + "\" height=\"" + height +
                    "\" fill=\"white\" />\n");

// Lo siguiente es donde uno define los estilos CSS para las celdas, las pistas y otros elementos gráficos.
            w.write(String.format("""
                    <style>
                        .cell { stroke:#B0B0B0; stroke-width:1; }
                        .grid-cell { stroke:#333333; stroke-width:2; }
                        .clue { font-family: sans-serif; font-size: %dpx; fill:#111; text-anchor: middle; dominant-baseline: central; }
                    </style>
                    """, fontClue));

//Este for que viene acá abajo es el que escribe las pistas de las columnas en el margen superior del SVG.
//Primero recorre cada fila de pistas de columna, luego cada columna y finalmente escribe el valor de la pista en la posición correcta.
            for (int r = 0; r < maxCol; r++) {
                for (int j = 0; j < n; j++) {
                    List<Integer> colP = pc.get(j);
                    int s = colP.size();
                    int idx = r - (maxCol - s);          
                    if (idx < 0) continue;               
                    int val = colP.get(idx);
//La condición del If asegura que solo se escriban las pistas que existen, evitando índices negativos. 
//Es decir, si una columna tiene menos pistas que el máximo, las posiciones superiores quedan vacías.
            
                    int cx = leftMargin + j * tam + tam / 2;
                    int cy =            (r * tam) + tam / 2; 
//Esto cx y cy calcula las coordenadas x e y para centrar el texto de la pista dentro de su celda correspondiente.
                    w.write("<rect class=\"cell\" x=\"" + (leftMargin + j * tam) + "\" y=\"" + (r * tam) + "\" width=\"" + tam +
                    "\" height=\"" + tam + "\" fill=\"none\" />\n");
//Este write dibuja un rectángulo vacío para cada celda de pista, proporcionando una guía visual.
                    w.write("<text class=\"clue\" x=\"" + cx + "\" y=\"" + cy + "\">" + val + "</text>\n");
                }
            }
//Aquí cierra el for que escribe las pistas de las columnas e inicia un for para escribir las pistas de las filas.
//El proceso es similar, pero se ajusta para alinear las pistas a la derecha.
            for (int i = 0; i < m; i++) {
                List<Integer> filaP = pf.get(i);
                int s = filaP.size();
                for (int c = 0; c < maxFila; c++) {
                    int idx = c - (maxFila - s);         
                    if (idx < 0) continue;
                    int val = filaP.get(idx);

                    int cx = (c * tam) + tam / 2;        
                    int cy = topMargin + i * tam + tam / 2;

                    w.write("<rect class=\"cell\" x=\"" + (c * tam) + "\" y=\"" + (topMargin + i * tam) + "\" width=\"" + tam +
                    "\" height=\"" + tam + "\" fill=\"none\" />\n");

                    w.write("<text class=\"clue\" x=\"" + cx + "\" y=\"" + cy + "\">" + val + "</text>\n");
                }
            }

//Aquí cierra el for que escribe las pistas de las filas e inicia un for para escribir la matriz principal.
//Cada celda se dibuja como un rectángulo, y su color depende de si está llena ('x') o vacía ('.').
//El color gris oscuro (#404040) representa una celda llena, mientras que el blanco representa una celda vacía.
//White se define con el nro. hexadecimal #FFFFFF, pero no se especifica en el código porque es el color por defecto.

            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    int x = leftMargin + j * tam;
                    int y = topMargin  + i * tam;
                    boolean filled = (matrix[i][j] == 'x');

                    String fill = filled ? "#404040" : "white";
                    w.write("<rect class=\"grid-cell\" x=\"" + x + "\" y=\"" + y + "\" width=\"" + tam +
                            "\" height=\"" + tam + "\" fill=\"" + fill + "\" />\n");
                }
            }

//Finalmente, se cierra la etiqueta SVG para completar el archivo.

            w.write("</svg>\n");
        } catch (Exception error) {
            System.err.println("Error al escribir SVG: " + error.getMessage());
        }
    }
}

//Aquí se cierra el bloque try-catch y el método imprimir, así como la clase SalidaSVG en su totalidad.
