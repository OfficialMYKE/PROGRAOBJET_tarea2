import java.util.Scanner;

/*
Michael Carrillo
Ejercicio 3: Tabla de multiplicar
•	Lee un número del 1 al 10.
•	Imprime su tabla de multiplicar usando for.
* */
public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); {

            System.out.println("Ingrese un numero del 1 al 10: ");
            double numero = sc.nextDouble();

            while (numero < 0 || numero >10) {
                System.out.println("Ingrese un numero valido: ");
                numero = sc.nextDouble();
            }

            for (int i = 0; i < 13; i++) {
                double multiplicacion = i * numero;
                System.out.println("muliplicacion "+i+" : "+numero+" x "+i+" = "+multiplicacion);
            }

        }

    }
}
