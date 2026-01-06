package ec.edu.espoch.examplealgoritmo;

import java.util.Scanner;

public class ExampleAlgoritmo {

    public static void main(String[] args) {

        System.out.println("PRUEBA DE DOS ALGORTIMOS(mayor entre 2N)"); //O(1)

        Functions x = new Functions();
        int resultado = 0;

        System.out.println("\nALGORITMO 1");

        long inicio = System.nanoTime();

        for (int i = 0; i < 30; i++) { //--> Se hizo pruebas de 10,20,30 
            resultado = x.alg1(10, 20);
        }

        long fin = System.nanoTime();
        long tiempo = fin - inicio;
        System.out.println("El mayor es: " + resultado);
        System.out.println("Tiempo de ejecucion (ns): " + tiempo);

        System.out.println("\n-----------------------------------------");

        System.out.println("\nALGORTIMO 2");

        long inicio2 = System.nanoTime();

        for (int i = 0; i < 30; i++) { //--> Se hizo pruebas de 10,20,30 
            resultado = x.alg2(10, 20);
        }

        long fin2 = System.nanoTime();
        long tiempo2 = fin2 - inicio2;

        System.out.println("El mayor es: " + resultado);
        System.out.println("Tiempo de ejecucion (ns): " + tiempo2);

    }
}
