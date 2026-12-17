package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StacksEjercicio2 {

    public static class InversorTexto{

        //Pila LIFO con un ArrayDeque para poder invertir los caracteres
        private final Deque<Character> pila = new ArrayDeque<>();

        //Se valida que no exista un texto nulo y que sea ASCII
        public boolean esEntradaValida(String text){
            if (text == null){
                return false;
            }
            for (int i = 0; i < text.length(); i++){
                if (text.charAt(i) > 127){
                    return false;
                }
            }
            return true;
        }

        //Limpia la pila y apila los caracteres en order
        public void apilarCaracteres(String text){
            pila.clear();
            for (int i = 0; i < text.length(); i++){
                pila.push(text.charAt(i));
            }
        }


        //Hace el proceso para poder hacer la inversion del textp   
        public String reverse(String text){
            if (!esEntradaValida(text)){
                throw new IllegalArgumentException("El texto deber ser no nulo y ASCII");
            }
            apilarCaracteres(text);

            // StrinBuilder -> Clase de java que permite armar y modificar 
            // textos poco a poco dentro de un mismo objeto mutable.
            StringBuilder resultado = new StringBuilder(pila.size());
            while (!pila.isEmpty()){
                resultado.append(pila.pop());
            }
            return resultado.toString();

        }

        //Para saber cuantos elementos quedan en la pila
        public int size(){
            return pila.size();
        }
         
    }
    public void run(){
        System.out.println("3.02 -> Inversor de Caracteres");
        
       //Arreglo de los 3 casos que se piden más uno adicional
        String[] casos = {"Java", "a b", "", "Hola 2027"};

        //Este for recorre el arreglo para que no hayan repeticiones 
        for(int i = 0; i < casos.length; i++){
            InversorTexto registro = new InversorTexto();
            String texto = casos[i];
            String invertido = registro.reverse(texto);

            System.out.println("Caso " + (i + 1) + " :\t\"" + texto 
                                + "\" -> \"" + invertido + "\" | Tamaño final :\t"
                                + registro.size());
        }

    }        
    
    
}