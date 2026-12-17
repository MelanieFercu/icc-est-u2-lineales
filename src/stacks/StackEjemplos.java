package stacks;

import java.util.Stack;

import models.Persona;

public class StackEjemplos {

    public StackEjemplos() {
        System.out.println("-------------------------------------------------");
        runEjemplo1();
        System.out.println("-------------------------------------------------");
        runEjemplo2();
        System.out.println("-------------------------------------------------");
        runEjemplo3();
        System.out.println("-------------------------------------------------");
        runEjemplo4();
    }

    private void runEjemplo1(){
        System.out.println("E1- Stack con arreglo");

        int[] stack = new int[5];
        int size = 0;

        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;

        //Peek
        System.out.println("Top: " + stack[size - 1]);

        //Pop
        int value = stack[--size];
        System.out.println("Saque -> " + value);
        System.out.println("New Top -> " + stack[size - 1]);
        System.out.println("Tamaño -> " + size );
        System.out.println("Tamaño -> " + stack.length);

    }

    private void runEjemplo2(){

        System.out.println("E2-> Stack ");

        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        System.out.println("Tamaño\t " + stack.size());
        System.out.println("Top\t" + stack.peek());
        System.out.println("Tamaño\t " + stack.size());
        System.out.println("Top\t" + stack.pop());
        System.out.println("Pila\t" + stack);
        
    }
    
    private void runEjemplo3(){
        System.out.println("E3-> Stack de objetos");
        Stack<Persona> stack = new Stack<>();
        stack.push(new Persona(1, "Juan", 20));
        stack.push(new Persona(2, "Maria", 22));
        stack.push(new Persona(3, "Ana", 24));
        stack.push(new Persona(4, "Pedro", 25));
        stack.push(new Persona(5, "Juan", 30));

        System.out.println("Pila\t" + stack);
        Persona persona = stack.pop();
        stack.pop();
        System.out.println(stack.pop());
        Persona persona2 = stack.peek();
        stack.push(persona);
        System.out.println("Tamaño\t" + stack.size());
    }

    private void runEjemplo4(){
        System.out.println("E4-> Validador");
        // (a + b) -> TRUE
        // (a + b} -> FALSE
        // [a + b) -> TRUE
        // {(a) + (a+b)} -> TRUE
        // {(a) + (a+b)] -> FALSE
        // ([a] + {a+b}) -> TRUE
        // ([a + {a+b}) -> FALSE

        //Expresion que se va a validar
        String c = "(() [])";
        Stack<Character> stack = new Stack<>();

        //toCharArray -> Convierte el texto en arreglo de caracteres para ir leyendo uno por uno
        for(char ch : c.toCharArray()){
            if(ch == '(' || ch == '[' || ch == '{'){    
                stack.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}'){

                //Se lo utiliza para preguntar si la pila esta vacia
                //Lo utilizamos para dar una expresion invalida porque hubo un cierre pero nunca una apertura
                if (stack.isEmpty()){
                    System.out.println("Expresión invalida");
                    return; //Corta el metodo
                }

                
                //Como va a haber un cierre con una pila no vacía, sacamos la última apertura para compararla.
                char u = stack.pop();
                //Verifica los posibles validos o invalidos
                if((u == '(' && ch != ')') 
                    || (u == '[' && ch != ']') 
                    || ( u == '{' && ch != '}')){
                    System.out.println("Expresión invalida");
                    return; //Corta el metodo
            
                } 
            }
        }   

            //Verifica si la pila ya se encuentra vacia o no, para saber si la expresion es valida
            if (stack.isEmpty()){
                System.out.println("Expresión válida");

            } else {
                System.out.println("Expresión invalida");
            }

        
    }
    
}

