/*
Michael Carrillo
Ejercicio 4 (opcional reto):
•	Pide nombre, edad y altura.
•	Si tiene más de 18 años y mide más de 1.60m, mostrar "Aceptado para el equipo".
•	Si no, mostrar "No cumple los requisitos".

*/

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int edad;
        double estatura;

        System.out.println("Ingrese su edad: ");
        edad = sc.nextInt();
        System.out.println("Ingrese su estatura: ");
        estatura = sc.nextDouble();

        if (edad > 18 && estatura >1.60){
            System.out.println("Aceptado para el equipo.");
        }
        else {
            System.out.println("No cumple los requisitos.");
        }
    }
}
