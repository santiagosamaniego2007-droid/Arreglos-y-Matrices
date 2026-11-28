/**
 * @author Eddy Santiago Samaniego González
 */
package ejercicios;

import java.util.Scanner;

public class Ejercicios {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] numeros = new double[10];
        double suma = 0;
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Numero " + i + ": ");
            numeros[i] = sc.nextDouble();
        }
        for (int i = 0; i < numeros.length; i++) {
            suma += numeros[i];
        }
        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + (suma / numeros.length));
        sc.close();
    }
}
