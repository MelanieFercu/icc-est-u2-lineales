package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StacksEjercicios4 {
    
    public static class CopiadoraPilas{
        public Deque<Integer> copiarPila(Deque<Integer> original){
            Deque<Integer> copiaPila = new ArrayDeque<>();
            if (original == null){
                return copiaPila;
            }

            Deque<Integer> auxiliar = new ArrayDeque<>();
            while (!auxiliar.isEmpty()){
                int elemento = auxiliar.pop();
                original.push(elemento);
                copiaPila.push(elemento);
            }
            return copiaPila;
        }

    }
    
    public void run(){
        System.out.println("3.06 -> Copia Independiente de una Pila");

        CopiadoraPilas copiadorPilas = new CopiadoraPilas();

        //Caso 1
        Deque<Integer> original1 = new ArrayDeque<>();
        original1.push(3);
        original1.push(2);
        original1.push(1);
        Deque<Integer> copia1 = copiadorPilas.copiarPila(original1);
        System.out.println("Caso 1 :\tOrignal = " + original1 
                + " | Copia :\t " + copia1 + " | Tamaño final :\t" 
                + original1.size());

        //Caso 2
        Deque<Integer> original2 = new ArrayDeque<>();
        Deque<Integer> copia2 = copiadorPilas.copiarPila(original2);
        System.out.println("Caso 2 :\tOriginal = " + original2
                + " | Copia :\t" + copia2 + " | Tamaño final :\t" 
                + original2.size());
        
        //Caso 3
        Deque<Integer> original3 = new ArrayDeque<>();
        original3.push(5);
        original3.push(5);
        Deque<Integer> copia3 = copiadorPilas.copiarPila(original3);
        System.out.println("Caso 3 :\tOriginal = " + original3
                + " | Copia :\t" + copia3 + " | Tamaño final :\t"
                + original3.size());

        //Caso 4
        Deque<Integer> original4 = new ArrayDeque<>();
        original4.push(5);
        original4.push(10);
        original4.push(15);
        Deque<Integer> copia4 = copiadorPilas.copiarPila(original4);
        if (!copia4.isEmpty()){
            copia4.pop();
        }
        System.out.println("Caso 4 :\tOriginal = " + original4
                + " | Copia :\t" + copia4 + " | Tamaño final :\t"
                + original4.size());
    }
}
