package ejercicios;

import java.util.Scanner;

// Mayor y menor con posición
public class Ejercicio03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[15];
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + i + ": ");
            numeros[i] = sc.nextInt();
        }
        int posMayor = 0, posMenor = 0;
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > numeros[posMayor]) posMayor = i;
            if (numeros[i] < numeros[posMenor]) posMenor = i;
        }
        System.out.println("Número mayor: " + numeros[posMayor]);
        System.out.println("Posición del mayor: " + posMayor);
        System.out.println("Número menor: " + numeros[posMenor]);
        System.out.println("Posición del menor: " + posMenor);
        sc.close();
    }
}
