package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class StacksEjercicio7 {
    
    public static class EliminadorValores{

        public int eliminarApariciones(Deque<Integer> pila, int objetivo){
            if (pila == null){
                throw new IllegalArgumentException("La pila no puede ser nula");
            }

            Deque<Integer> auxiliar = new ArrayDeque<>();
            int eliminados = 0;

            //Pasar a auxiliar los valores distintos de objetivo
            while (!pila.isEmpty()){
                int actual = pila.pop();
                if (actual == objetivo){
                    eliminados++;

                } else {
                    auxiliar.push(actual);
                }
            }

            //Retorna los valores conservados a la pila original 
            while (!auxiliar.isEmpty()){
                pila.push(auxiliar.pop());
            }

            return eliminados;
        }

        public List<Integer> listaBaseTope(Deque<Integer> pila){
            Deque<Integer> aux = new ArrayDeque<>();
            List<Integer> elementos = new ArrayList<>();

            while (!pila.isEmpty()){
                aux.push(pila.pop());
            }
            while (!aux.isEmpty()){
                int valor = aux.pop();
                pila.push(valor);
                elementos.add(valor);
            }
            return elementos;
        }
    }

    //Metodo para ejecutar
    public void run(){

        System.out.println("3.07 -> Eliminación de un valor");
        EliminadorValores eliminador = new EliminadorValores();

        //Caso 1
        Deque<Integer> c1 = new ArrayDeque<>();
        c1.push(2);
        c1.push(4);
        c1.push(2);
        c1.push(7);
        int cant1 = eliminador.eliminarApariciones(c1, 2);
        System.out.println("Caso 1 :\tEstado final = " + eliminador.listaBaseTope(c1)
                + " | Cantidad eliminada :\t" + cant1);

        //Caso 2
        Deque<Integer> c2 = new ArrayDeque<>();
        c2.push(1);
        c2.push(3);
        int cant2 = eliminador.eliminarApariciones(c2, 8);
        System.out.println("Caso 2 :\tEstado final = " + eliminador.listaBaseTope(c2)
                + " | Cantidad eliminada :\t" + cant2);

        //Caso 3
        Deque<Integer> c3 = new ArrayDeque<>();
        c3.push(5);
        c3.push(5);
        int cant3 = eliminador.eliminarApariciones(c3, 5);
        System.out.println("Caso 3 :\tEstado final = " + eliminador.listaBaseTope(c3)
                + " | Cantidad eliminada :\t" + cant3);

        //Caso 4
        Deque<Integer> c4 = new ArrayDeque<>();
        c4.push(3);
        c4.push(6);
        c4.push(9);
        c4.push(1);
        c4.push(9);
        int cant4 = eliminador.eliminarApariciones(c4, 9);
        System.out.println("Caso 4 :\tEstado final = " + eliminador.listaBaseTope(c4)
                + " | Cantidad eliminada :\t" + cant4);

    }
}
