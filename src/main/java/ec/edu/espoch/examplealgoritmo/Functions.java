package ec.edu.espoch.examplealgoritmo;

public class Functions {
    
    // Ambos algoritmos tienen complejidad O(1), pero utilizan enfoques distintos
    
    public int alg1(int a, int b) {
        int mayor;
        if (a > b) {
            mayor = a;
        } else {
            mayor = b;
        }
        //System.out.println("El mayor es: " + mayor);
        return mayor;
    }

    public int alg2(int a, int b) {
        int mayor = Math.max(a, b);
        //System.out.println("El mayor es: " + mayor);
        return mayor;
    }
}
