package ec.edu.espoch.examplealgoritmo;

import java.util.Scanner;

public class ExampleAlgoritmo {

    public static void main(String[] args) {

        System.out.println("PRUEBA DE DOS ALGORTIMOS(mayor entre 2N)"); //O(1)

        Functions x = new Functions();
        int resultado = 0;

        System.out.println("\nALGORITMO 1");
        
        long total1 = 0; 

        for (int i = 0; i < 30; i++) { //--> Se hizo pruebas de 10,20,30 
            long inicio = System.nanoTime();
            resultado = x.alg1(10, 20);
            long fin = System.nanoTime();
            long tiempo = fin - inicio;
            System.out.println((i+1) + "|" +"Tiempo de ejecucion (ns): " + tiempo);
            total1 = total1 + tiempo;
        }
        System.out.println("Promedio: " + (total1/30));
        System.out.println("El mayor es: " + resultado);
        
        
        System.out.println("\n-----------------------------------------");

        System.out.println("\nALGORTIMO 2");
        
        long total = 0;

        for (int i = 0; i < 30; i++) { //--> Se hizo pruebas de 10,20,30 
            long inicio2 = System.nanoTime();
            resultado = x.alg2(10, 20);
            long fin2 = System.nanoTime();
            long tiempo2 = fin2 - inicio2;
            System.out.println((i+1) + "|" +"Tiempo de ejecucion (ns): " + tiempo2);
            total = total + tiempo2;
        }
        
        System.out.println("Promedio: " + (total/30));
        System.out.println("El mayor es: " + resultado);

    }
}
