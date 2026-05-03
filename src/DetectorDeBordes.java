public class DetectorDeBordes {

    /**
     * Tabla de sumas acumuladas de la matriz original.
     */
    static long[][] prefixSum;

    /**
     * Tabla de sumas acumuladas de los valores al cuadrado.
     */
    static long[][] prefixSumCuad;

    /**
     * Construye las dos tablas de prefijos a partir de la imagen.
     * Usa inclusión-exclusión para que cada celda acumule la suma
     * de todo el rectángulo desde (0,0) hasta (i,j).
     *
     * @param matriz imagen en escala de grises
     * @param n      dimensión de la imagen (N×N)
     */
    static void crearSumasAcumuladas(int[][] matriz, int n) {
        prefixSum = new long[n][n];
        prefixSumCuad = new long[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                prefixSum[i][j] = matriz[i][j];

                if (i > 0) prefixSum[i][j] += prefixSum[i - 1][j];
                if (j > 0) prefixSum[i][j] += prefixSum[i][j - 1];
                if (i > 0 && j > 0) prefixSum[i][j] -= prefixSum[i - 1][j - 1];

                prefixSumCuad[i][j] = matriz[i][j] * matriz[i][j];

                if (i > 0) prefixSumCuad[i][j] += prefixSumCuad[i - 1][j];
                if (j > 0) prefixSumCuad[i][j] += prefixSumCuad[i][j - 1];
                if (i > 0 && j > 0) prefixSumCuad[i][j] -= prefixSumCuad[i - 1][j - 1];
            }
        }
    }

    /**
     * Devuelve la suma de una subregión cuadrada de tamaño k×k
     * que empieza en (f_inicio, c_inicio).
     * Aplica la fórmula de prefijos para hacerlo en O(1).
     *
     * @param matriz   tabla de prefijos a consultar
     * @param f_inicio fila superior izquierda de la ventana
     * @param c_inicio columna superior izquierda de la ventana
     * @param k        tamaño del lado de la ventana
     * @return         suma de los valores dentro de la subregión
     */
    static long consultarMatrizSuma(long[][] matriz, int f_inicio, int c_inicio, int k) {

        int f_final = f_inicio + k - 1;
        int c_final = c_inicio + k - 1;

        long suma = matriz[f_final][c_final];

        if (f_inicio > 0) suma -= matriz[f_inicio - 1][c_final];
        if (c_inicio > 0) suma -= matriz[f_final][c_inicio - 1];
        if (f_inicio > 0 && c_inicio > 0)
            suma += matriz[f_inicio - 1][c_inicio - 1];

        return suma;
    }

    /**
     * Calcula el promedio de los píxeles dentro de una ventana k×k.
     *
     * @param f_inicio fila superior izquierda de la ventana
     * @param c_inicio columna superior izquierda de la ventana
     * @param k        tamaño del lado de la ventana
     * @return         promedio de intensidades en la ventana
     */
    static double media(int f_inicio, int c_inicio, int k) {
        return (double) consultarMatrizSuma(prefixSum, f_inicio, c_inicio, k) / (k * k);
    }

    /**
     * Calcula la desviación estándar de los píxeles en una ventana k×k.
     * Usa la identidad Var(X) = E[X²] - E[X]² para obtenerla
     * directamente desde las tablas de prefijos.
     *
     * @param f_inicio fila superior izquierda de la ventana
     * @param c_inicio columna superior izquierda de la ventana
     * @param media    promedio ya calculado de la ventana
     * @param k        tamaño del lado de la ventana
     * @return         desviación estándar de la ventana
     */
    static double desviacionEstandar(int f_inicio, int c_inicio, double media, int k) {
        double varianza = (double) consultarMatrizSuma(prefixSumCuad, f_inicio, c_inicio, k) / (k * k) - media * media;

        return Math.sqrt(varianza);
    }

    /**
     * Recorre la imagen y marca como borde cada píxel cuya intensidad
     * se aleje más de T desviaciones estándar del promedio de su ventana.
     * Los píxeles del margen (donde la ventana no cabe completa) se ignoran.
     *
     * @param imagen imagen de entrada en escala de grises
     * @param n      dimensión de la imagen (N×N)
     * @param K      tamaño de la ventana de análisis
     * @param T      umbral de sensibilidad
     * @return       matriz booleana donde true indica píxel de borde
     */
    public static boolean[][] detectarBorde(int[][] imagen, int n, int K, double T) {
        crearSumasAcumuladas(imagen, n);
        boolean[][] bordes = new boolean[n][n];
        int centro = K / 2;

        for (int fila = centro; fila < n - centro; fila++) {
            for (int col = centro; col < n - centro; col++) {

                int filaInicio = fila - centro;
                int colInicio = col - centro;

                double media = media(filaInicio, colInicio, K);
                double desviacion = desviacionEstandar(filaInicio, colInicio, media, K);

                bordes[fila][col] = Math.abs(imagen[fila][col] - media) > T * desviacion;
            }
        }
        return bordes;
    }

    /**
     * Imprime el mapa de bordes en consola.
     * Usa ▮ para los bordes detectados y ▯ para el resto.
     *
     * @param esBorde matriz booleana resultado de detectarBorde
     */
    public static void imprimirBordes(boolean[][] esBorde) {
        for (boolean[] filaBordes : esBorde) {
            for (boolean pixel : filaBordes) {
                if (pixel == true)
                    System.out.print(" ▮ ");
                else
                    System.out.print(" ▯ ");
            }
            System.out.println("");
        }
    }
}