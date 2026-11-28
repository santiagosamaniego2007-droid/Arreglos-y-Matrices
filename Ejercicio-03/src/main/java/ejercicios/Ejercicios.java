/**
 * @author Eddy Santiago Samaniego González
 */
package ejercicios;

import java.util.Scanner;

public class Ejercicios {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[15];
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Numero " + i + ": ");
            numeros[i] = sc.nextInt();
        }
        int posMayor = 0;
        int posMenor = 0;
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > numeros[posMayor]) {
                posMayor = i;
            }
            if (numeros[i] < numeros[posMenor]) {
                posMenor = i;
            }
        }
        System.out.println("Numero mayor: " + numeros[posMayor]);
        System.out.println("Posicion del mayor: " + posMayor);
        System.out.println("Numero menor: " + numeros[posMenor]);
        System.out.println("Posicion del menor: " + posMenor);
        sc.close();
    }
}
