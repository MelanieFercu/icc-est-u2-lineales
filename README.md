# Estructuras de datos lineales

**Proyecto:** `icc-est-u2-lineales`  
**Integrante:** Melanie Barzallo

## Descripción

Proyecto de implementación de estructuras de datos lineales en Java.
Organiza ejemplos, demostraciones guiadas y ejercicios prácticos de
pilas (stacks).

## Organización del proyecto

```text
src/
├── App.java
├── models/
│   └── Person.java
├── stacks/
|    ├── StacksEjemplos.java
|    ├── demos/
|    │   ├── StacksDemos.java
|    │   ├── StackDemo1.java
|    │   ├── StackDemo2.java
|    |   └── StackDemo3.java
|    └── exercises/
|        ├── StacksEjercicios.java
|        ├── StackEjercicio1.java
|        ├── StackEjercicio2.java
|        ├── StackEjercicio3.java
|        ├── StackEjercicio5.java
|        ├── StackEjercicio6.java
|        ├── StackEjercicio7.java
|        └── StackEjercicio10.java
|
└── .gitignore
```

## Componentes

| Componente | Responsabilidad |
|---|---|
| `App.java` | Punto de entrada del proyecto. |
| `models/` | Modelos de datos compartidos. |
| `stacks/` | Implementaciones y aplicaciones de pilas. |
| `demos/` | Demostraciones guiadas del material teórico. |
| `exercises/` | Soluciones de ejercicios prácticos. |
| `*Ejemplos.java` | Ejemplos desarrollados en clase. |
| `*Demos.java` | Coordinación de las demostraciones. |
| `*Ejercicios.java` | Coordinación de los ejercicios. |

## Ejecución

`App.java` constituye el único punto de entrada del proyecto.

Las clases coordinadoras ejecutan los ejemplos, demostraciones
y ejercicios correspondientes a cada estructura de datos.

Cada demostración y ejercicio se implementa en un archivo
independiente, sin definir métodos `main` adicionales.

## Modelos compartidos

El paquete `models` contiene las clases reutilizables por las
diferentes estructuras de datos.

```java
public record Person(int id, String name, int age) {}
```


![alt text](assets/image.png)

## Demostraciones Guiadas

Implementaciones en `scr/stacks/demos/` coordinar por `StackDemos` e invocar desde `App.java`:
- **`StackDemo1.java`**: Validación de delimitadores
- **`StackDemo2.java`**: Inversión del orden de palabras
- **`StackDemo3.java`**: Evaluación de expreiones posfijas
- **`StacksDemos.java`**: Clase coordinadora que ejecuta run() de cada demostración desde su constructor.

## Ejercicios practicos 
Implementaciones en `scr/stacks/exercises/` coordinadas por `StacksEjercicios` e invocadas desde `App.java`:

- **`StackEjercicio1.java`**: Registro de números.
- **`StackEjercicio2.java`**: Inversión de caracteres.
- **`StackEjercicio3.java`**: Extracción de los últimos k elementos.
- **`StackEjercicio5.java`**: Conversión decimal a binario.
- **`StackEjercicio6.java`**: Copia independiente de una pila.
- **`StackEjercicio7.java`**: Eliminación de un valor.
- **`StackEjercicio10.java`**: Ordenamiento mediante pilas.
- **`StackEjercicios.java`**: Clase coordinadora que ejecuta `run()` de cada ejercicio desde su constructor.



## Material de referencia

- [Pilas en Java](https://pablot18.github.io/icc-mat-estructura_datos/03-data-structures/3.1.1-stacks/java/index.html)