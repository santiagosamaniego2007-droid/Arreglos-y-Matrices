/**
 * @author Eddy Santiago Samaniego González
 */
package ejercicios;

import java.util.Scanner;

public class Ejercicios {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[20];
        int pares = 0;
        int impares = 0;
        long sumaPares = 0;
        long sumaImpares = 0;
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Numero " + i + ": ");
            numeros[i] = sc.nextInt();
        }
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                pares++;
                sumaPares += numeros[i];
            } else {
                impares++;
                sumaImpares += numeros[i];
            }
        }
        System.out.println("Cantidad de pares: " + pares);
        System.out.println("Cantidad de impares: " + impares);
        System.out.println("Suma de pares: " + sumaPares);
        System.out.println("Suma de impares: " + sumaImpares);
        sc.close();
    }
}
