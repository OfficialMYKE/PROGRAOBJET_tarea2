/*
Michael Carrillo
Ejercicio 2: Números pares
•	Pregunta cuántos números se van a ingresar.
•	Usa un for para leer cada número.
•	Muestra cuántos números pares se ingresaron.

* */

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuantos numeros va a ingresar? ");
        int cantidad = sc.nextInt();

        int[] numeros = new int[cantidad];
        int pares = 0;

        for (int i = 1; i <= cantidad; i++) {
            System.out.print("Ingrese el numero " + i + ": ");
            numeros[i - 1] = sc.nextInt();

            if (numeros[i - 1] % 2 == 0) {
                pares++;
            }
        }

        System.out.println("Se ingresaron " + pares + " numeros pares");
        sc.close();
    }
}



