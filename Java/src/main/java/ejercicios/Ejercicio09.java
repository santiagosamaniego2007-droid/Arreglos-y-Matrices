package ejercicios;

import java.util.Scanner;

// Mayor y menor de matriz
public class Ejercicio09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[5][5];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Fila " + i + ", columna " + j + ": ");
                matriz[i][j] = sc.nextInt();
            }
        }
        int mayor = matriz[0][0], menor = matriz[0][0];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (matriz[i][j] > mayor) mayor = matriz[i][j];
                if (matriz[i][j] < menor) menor = matriz[i][j];
            }
        }
        System.out.println("Mayor valor: " + mayor);
        System.out.println("Menor valor: " + menor);
        sc.close();
    }
}
