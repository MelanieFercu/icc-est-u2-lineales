package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StacksEjercicio10 {
    
    public static class OrdenadorPila{
        
        public void ordenarMenorTope(Deque<Integer> pila){
            if (pila == null){
                throw new IllegalArgumentException("La pila no puede ser nula");

            }

            Deque<Integer> auxiliar = new ArrayDeque<>();
            int actual;

            while (!pila.isEmpty()){
                actual = pila.pop();

                while (!auxiliar.isEmpty() && auxiliar.peek() < actual){
                    pila.push(auxiliar.pop());
                }

                auxiliar.push(actual);
            }

            while (!auxiliar.isEmpty()){
                pila.push(auxiliar.pop());
            }
        } 

        public String obtenerExtraccion(Deque<Integer> pila){
            if (pila.isEmpty()){
                return "Sin elementos";
            }

            StringBuilder sb = new StringBuilder();
            while (!pila.isEmpty()){
                if (sb.length() > 0){
                    sb.append(", ");

                }
                sb.append(pila.pop());
            }
            return sb.toString();
        }
    }

    //Metodos para ejecutar 
    public void run(){
        System.out.println("3.10 -> Ordenamiento mediante pilas");
        OrdenadorPila ordenador = new OrdenadorPila();

        //Caso 1
        Deque<Integer> c1 = new ArrayDeque<>();
        c1.push(3);
        c1.push(1);
        c1.push(4);
        c1.push(2);
        ordenador.ordenarMenorTope(c1);
        System.out.println("Caso 1 :\t" + ordenador.obtenerExtraccion(c1));

        //Caso 2
        Deque<Integer> c2 = new ArrayDeque<>();
        c2.push(2);
        c2.push(-1);
        c2.push(2);
        ordenador.ordenarMenorTope(c2);
        System.out.println("Caso 2 :\t" + ordenador.obtenerExtraccion(c2));

        //Caso 3
        Deque<Integer> c3 = new ArrayDeque<>();
        ordenador.ordenarMenorTope(c3);
        System.out.println("Caso 3 :\t" + ordenador.obtenerExtraccion(c3));

        //Caso 4(extra)
        Deque<Integer> c4 = new ArrayDeque<>();
        c4.push(3);
        c4.push(5);
        c4.push(0);
        c4.push(2);
        ordenador.ordenarMenorTope(c4);
        System.out.println("Caso 4 :\t" + ordenador.obtenerExtraccion(c4));

    }
}
