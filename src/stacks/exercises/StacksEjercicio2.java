package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class StacksEjercicio2 {
    
    public static class ExtractorElementos{
        public int[] sacarUltimos(Deque<Integer> pila, int k){
            if (pila == null){
                throw new IllegalArgumentException("La pila no puede ser nula");
            }
            if (k < 0){
                throw new IllegalArgumentException("k no debe ser negativo");
            }
            if (k == 0 || pila.isEmpty()){
                return new int[0];
            }

            int total = Math.min(k, pila.size());
            int[] retirados = new int[total];

            for (int i = 0; i < total; i++){
                retirados[i] = pila.pop();
            }
            return retirados;

        }
    }

    public void run(){
        System.out.println("3.03 -> Extracción de los últimos k elementos");
        ExtractorElementos extractor = new ExtractorElementos();

        //Caso 1
        Deque<Integer> p1 = new ArrayDeque<>();
        p1.push(1);
        p1.push(2);
        p1.push(3);
        int[] r1 = extractor.sacarUltimos(p1, 2);
        System.out.println("Caso 1 :\tRetorno = " + Arrays.toString(r1)
                    + " | Tamaño final :\t" + p1.size()
                    + " | Restante :\t" + p1);
        
        //Caso 2
        Deque<Integer> p2 = new ArrayDeque<>();
        p2.push(1);
        int[] r2 = extractor.sacarUltimos(p2, 5);
        System.out.println("Caso 2 .\tRetorno = " + Arrays.toString(r2)
                + " | Tamaño final :\t" + p2.size()
                + " | Restante :\t" + p2);
        
        //Caso 3
        Deque<Integer> p3 = new ArrayDeque<>();
        p3.push(1);
        int[] r3 = extractor.sacarUltimos(p3, 0);
        System.out.println("Caso 3 :\tRetorno = " + Arrays.toString(r3)
                + " | Tamaño final :\t" + p3.size()
                + " | Restante :\t" + p3);
        
        //Caso 4
        Deque<Integer> p4 = new ArrayDeque<>();
        p4.push(5);
        p4.push(10);
        p4.push(15);
        p4.push(20);
        int[] r4 = extractor.sacarUltimos(p4, 3);
        System.out.println("Caso 4 :\tRetorno = " + Arrays.toString(r4)
                + " | Tamaño final :\t" + p4.size()
                + " | Restante :\t" + p4);
    }
}
