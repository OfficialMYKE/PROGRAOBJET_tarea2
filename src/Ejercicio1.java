/*
Michael Carrillo
 Ejercicio 1: Notas del estudiante
•	Pide el nombre del estudiante.
•	Solicita tres notas (double).
•	Calcula el promedio.
•	Muestra si aprueba (>=7) o reprueba.
*/

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nombre;
        System.out.print("Ingrese el nombre del estudiante: ");
        nombre = sc.nextLine();

        double nota1;
        double nota2;
        double nota3;
        System.out.print("Ingrese 3 notas:  "+ System.lineSeparator());
        nota1 = sc.nextDouble();
        nota2 = sc.nextDouble();
        nota3 = sc.nextDouble();

        double promedio = (nota1 + nota2 + nota3)/3;

        if (promedio >= 7){
            System.out.print("El estudiante " +nombre+ " Aprueba con el promedio de " +promedio);
        }
        else{
            System.out.print("El estudiante " +nombre+ " No aprueba con el promedio de " +promedio);
        }
    }
}
