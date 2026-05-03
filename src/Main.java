import java.util.Scanner;

/**
 * Punto de entrada del sistema de detección de bordes.
 * Carga la imagen de prueba, pide el tamaño de ventana por consola
 * y muestra el mapa de bordes resultante.
 */
public class Main {

    /**
     * Lee el tamaño de ventana K ingresado por el usuario,
     * ejecuta la detección de bordes e imprime el resultado.
     *
     * @param args argumentos de línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        System.out.println("===================================================================");
        System.out.println("===| SISTEMA DE IDENTIFICACIÓN DE BORDES Y REGIONES DE CULTIVO |===");
        System.out.println("===================================================================");

        int[][] imagen = Matriz.getMatriz();

        double T = 0.5; // umbral de sensibilidad fijo para esta imagen.
        int n = imagen.length;
        int K;

        Scanner sc = new Scanner(System.in);

        // K debe ser impar, al menos 3 y no mayor que la imagen
        do {
            System.out.println("Ingrese el tamaño de la ventana local (impar mayor que 3)");
            K = sc.nextInt();
            if (K < 3 || K % 2 == 0 || K > n) {
                System.out.println("Error: K debe ser impar y mayor que 3. Intente de nuevo.");
            }
        } while (K < 3 || K % 2 == 0 || K > n);

        System.out.println("----------------------------------------");
        System.out.println("-------------| RESULTADOS |-------------");
        System.out.println("----------------------------------------");

        boolean[][] bordes = DetectorDeBordes.detectarBorde(imagen, n, K, T);
        DetectorDeBordes.imprimirBordes(bordes);
    }
}