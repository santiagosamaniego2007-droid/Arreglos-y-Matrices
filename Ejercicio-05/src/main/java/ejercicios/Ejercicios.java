/**
 * @author Eddy Santiago Samaniego González
 */
package ejercicios;

import java.util.Scanner;

public class Ejercicios {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] numeros = new double[12];
        for (int i = 0; i < numeros.length; i++) {
            double numero;
            do {
                System.out.print("Numero positivo en posicion " + i + ": ");
                numero = sc.nextDouble();
            } while (numero <= 0);
            numeros[i] = numero + i;
        }
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posicion " + i + ": " + numeros[i]);
        }
        sc.close();
    }
}
