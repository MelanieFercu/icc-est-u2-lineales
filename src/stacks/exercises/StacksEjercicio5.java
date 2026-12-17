package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StacksEjercicio5 {
    
    public static class ConvertidorBinario{

        public String aBinario(int numero){
            if (numero < 0){
            throw new IllegalArgumentException("El numero no debe ser negativo");

            }
            if (numero == 0){
            return "0";
            }
            
            Deque<Integer> residuos = new ArrayDeque<>();
            int actual = numero;

            //Divide sucesivamente entre 2 y apila el residuo
            while (actual > 0){
                residuos.push(actual % 2);
                actual /= 2;
            }

            //Extrae en orden LIFO para formar el número binario
            StringBuilder binario = new StringBuilder();
            while (!residuos.isEmpty()){
                binario.append(residuos.pop());
            }
            return binario.toString();
        }
    }

    //Ejecucion de los 4 casos
    public void run(){
        System.out.println("3.05 -> Conversión decimal a binario");
        
        
        //Caso 1
        ConvertidorBinario convertidor1 = new ConvertidorBinario();
        int n1 = 13;
        System.out.println("Caso 1 :\t" + n1 + " -> " + convertidor1.aBinario(n1));

        //Caso 2
        ConvertidorBinario convertidor2 = new ConvertidorBinario();
        int n2 = 8;
        System.out.println("Caso 2 :\t" + n2 + " -> " + convertidor2.aBinario(n2));

        //Caso 3
        ConvertidorBinario convertidor3 = new ConvertidorBinario();
        int n3 = 0;
        System.out.println("Caso 3 :\t" + n3 + " -> " + convertidor3.aBinario(n3));

        //Caso 4
        ConvertidorBinario convertidor4 = new ConvertidorBinario();
        int n4 = 42;
        System.out.println("Caso 4 :\t" + n4 + " -> " + convertidor4.aBinario(n4));

    }
}
