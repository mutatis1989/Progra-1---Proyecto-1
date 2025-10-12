package ucr.ci0112.nanogramas;

import java.util.List;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;

/*
 * public class SalidaSVG{
 * 
 * try{
 *  FileWriter fw = new FileWriter("output/image.svg");
 *  BufferedWriter writer = new BufferedWriter(fw);
 * 
 * int width = 400;
 * int height = 400; 
 * 
 * writer.write("<svg width=\"" + width + "\" height=\"" + height + "\""
 * + " xmlns=\"http://www.w3.org/2000/svg\"" + " xmlns:link=\"http://www.w3.org/1999/xlink\">");
 * 
 * writer.newLine();
 * 
 * writer.write("</svg>");
 * 
 *  fw.close(); * 
 * } catch (IOException error) {
 * 
 * System.err.println("Error al escribir el archivo SVG: " + error.getMessage());
 * 
 * }
 * 
 * 
 */


public class SalidaSVG {

    public static void imprimir(
        String path,
        int tam,                      // tamaño de cada celda (px)
        char[][] matrix,              // ¡OJO! aquí llega "vista" (respeta -h/-v)
        List<List<Integer>> pf,       // pistas Fila
        List<List<Integer>> pc        // pistas Columna
    ) {
        int m = matrix.length;
        int n = matrix[0].length;

        // 1) Profundidades (máximo largo de pistas)
        int maxFila = 0;
        for (var filaP : pf) maxFila = Math.max(maxFila, filaP.size());
        int maxCol = 0;
        for (var colP : pc) maxCol = Math.max(maxCol, colP.size());

        // 2) Márgenes (espacio para las pistas alrededor de la grilla)
        int gap = Math.max(6, tam / 2);       // respiración visual
        int leftMargin = maxFila * tam + gap; // ancho del bloque de pistas de fila
        int topMargin  = maxCol  * tam + gap; // alto del bloque de pistas de columna

        // 3) Dimensiones del lienzo
        int width  = leftMargin + n * tam + gap;
        int height = topMargin  + m * tam + gap;

        // 4) Tipografías (legibles)
        int fontMatrix = Math.max(10, (int)Math.round(tam * 0.6)); // si alguna vez ponés letras en celdas
        int fontClue = Math.max(10, (int)Math.round(tam * 0.6)); // números de pistas

        try (BufferedWriter w = new BufferedWriter(new FileWriter(path))) {
            // Cabecera SVG
            w.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
            w.write("<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"" + width +
                    "\" height=\"" + height + "\" viewBox=\"0 0 " + width + " " + height + "\">\n");

            // Fondo
            w.write("<rect x=\"0\" y=\"0\" width=\"" + width + "\" height=\"" + height +
                    "\" fill=\"white\" />\n");

            // Estilos básicos
            w.write(String.format("""
                    <style>
                        .cell { stroke:#B0B0B0; stroke-width:1; }
                        .grid-cell { stroke:#333333; stroke-width:2; }
                        .clue { font-family: sans-serif; font-size: %dpx; fill:#111; text-anchor: middle; dominant-baseline: central; }
                    </style>
                    """, fontClue));

            // 5) Pistas de columnas (encabezado, arriba)
            // r recorre las "filas" del encabezado (0..maxCol-1)
            for (int r = 0; r < maxCol; r++) {
                for (int j = 0; j < n; j++) {
                    List<Integer> colP = pc.get(j);
                    int s = colP.size();
                    int idx = r - (maxCol - s);          // MISMA fórmula que en ASCII
                    if (idx < 0) continue;               // no hay número en esta fila
                    int val = colP.get(idx);

                    // coordenadas del centro del texto
                    int cx = leftMargin + j * tam + tam / 2;
                    int cy =            (r * tam) + tam / 2;  // r ya está “arriba” alineado

                    w.write("<rect class=\"cell\" x=\"" + (leftMargin + j * tam) + "\" y=\"" + (r * tam) + "\" width=\"" + tam +
                    "\" height=\"" + tam + "\" fill=\"none\" />\n");

                    w.write("<text class=\"clue\" x=\"" + cx + "\" y=\"" + cy + "\">" + val + "</text>\n");
                }
            }

            // 6) Pistas de filas (margen izquierdo, a la izquierda)
            for (int i = 0; i < m; i++) {
                List<Integer> filaP = pf.get(i);
                int s = filaP.size();
                for (int c = 0; c < maxFila; c++) {
                    int idx = c - (maxFila - s);         // MISMA fórmula que ASCII (alinear a derecha)
                    if (idx < 0) continue;
                    int val = filaP.get(idx);

                    int cx = (c * tam) + tam / 2;        // c corre dentro del margen izquierdo
                    int cy = topMargin + i * tam + tam / 2;

                    w.write("<rect class=\"cell\" x=\"" + (c * tam) + "\" y=\"" + (topMargin + i * tam) + "\" width=\"" + tam +
                    "\" height=\"" + tam + "\" fill=\"none\" />\n");

                    w.write("<text class=\"clue\" x=\"" + cx + "\" y=\"" + cy + "\">" + val + "</text>\n");
                }
            }

            // 7) Celdas de la grilla (. / x) — usamos "vista" (respeta -h/-v)
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    int x = leftMargin + j * tam;
                    int y = topMargin  + i * tam;
                    boolean filled = (matrix[i][j] == 'x');

                    String fill = filled ? "#404040" : "white"; // Gris oscuro, no negro
                    w.write("<rect class=\"grid-cell\" x=\"" + x + "\" y=\"" + y + "\" width=\"" + tam +
                            "\" height=\"" + tam + "\" fill=\"" + fill + "\" />\n");
                }
            }

            // 8) (Opcional) líneas gruesas cada 5 para guiar la vista
            // for (int j = 0; j <= n; j += 5) { … } // verticales
            // for (int i = 0; i <= m; i += 5) { … } // horizontales

            w.write("</svg>\n");
        } catch (Exception error) {
            System.err.println("Error al escribir SVG: " + error.getMessage());
        }
    }
}
