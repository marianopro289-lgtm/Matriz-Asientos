import java.util.Scanner;

public class actividad {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int[][] asientos = new int[3][4];
        int f, c;

        System.out.print("Ingrese fila (0 a 2): ");
        f = leer.nextInt();

        System.out.print("Ingrese columna (0 a 3): ");
        c = leer.nextInt();

        if (f >= 0 && f < 3 && c >= 0 && c < 4) {
            asientos[f][c] = 1;

            System.out.println("Estado de la sala:");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 4; j++) {
                    System.out.print(asientos[i][j] + " ");
                }
                System.out.println();
            }
        } else {
            System.out.println("Fila o columna fuera de rango.");
        }

        leer.close();
    }
}