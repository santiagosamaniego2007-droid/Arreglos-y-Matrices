package ejercicios;

import java.util.Scanner;

// Modificación del arreglo
public class Ejercicio05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] numeros = new double[12];
        for (int i = 0; i < numeros.length; i++) {
            double numero;
            do {
                System.out.print("Número positivo en posición " + i + ": ");
                numero = sc.nextDouble();
            } while (numero <= 0);
            numeros[i] = numero + i;
        }
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posición " + i + ": " + numeros[i]);
        }
        sc.close();
    }
}
