/**
 * Imagen de prueba en escala de grises representada como una matriz 15×15.
 * Simula una figura con tres niveles de intensidad:
 * fondo oscuro (10), región clara (220) y núcleo brillante (240).
 */
public class Matriz {

    /**
     * Matriz 15×15 que representa la imagen de prueba.
     * El fondo tiene valor 10, el rectángulo exterior 220
     * y el bloque central 240.
     */
    private static int[][] matriz = new int[][] {

            { 10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10},
            { 10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10},
            { 10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10},
            { 10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10},
            { 10,  10,  10,  10, 220, 220, 220, 220, 220, 220, 220,  10,  10,  10,  10},
            { 10,  10,  10,  10, 220, 220, 220, 220, 220, 220, 220,  10,  10,  10,  10},
            { 10,  10,  10,  10, 220, 220, 240, 240, 240, 220, 220,  10,  10,  10,  10},
            { 10,  10,  10,  10, 220, 220, 240, 240, 240, 220, 220,  10,  10,  10,  10},
            { 10,  10,  10,  10, 220, 220, 240, 240, 240, 220, 220,  10,  10,  10,  10},
            { 10,  10,  10,  10, 220, 220, 220, 220, 220, 220, 220,  10,  10,  10,  10},
            { 10,  10,  10,  10, 220, 220, 220, 220, 220, 220, 220,  10,  10,  10,  10},
            { 10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10},
            { 10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10},
            { 10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10},
            { 10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10,  10},
    };

    /**
     * Devuelve la matriz de la imagen de prueba.
     *
     * @return matriz 15×15 con los valores de intensidad
     */
    public static int[][] getMatriz() { return matriz; }
}