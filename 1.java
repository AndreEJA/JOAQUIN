// Online Java Compiler
// Use this editor to write, compile and run your Java code online

import java.util.*;

class Main {
    public static int sumArray(int[] arr) {
        // Tomamos el valor de suma
        int s = 0;
        // Ciclamos por cada indice sumando a nuestra variable
        for(int i = 0; i < arr.length; i++) {
            s += arr[i];
        }
        // Retornamos la suma
        return s;
    }
    public static int safeInt(Scanner sc, String prompt) {
        // Loop infinito hasta que el input sea valido
        while(true) {
            try {
                // Imprimimos el prompt
                System.out.print(prompt);
                // Parseamos a integer, el try catch sirve de safety net
                return Integer.parseInt(sc.nextLine());
            } catch(Exception err) {
                // Mostramos el error en caso de error
                System.out.printf("Hubo un error! %s\n", err);
            }
        }
    }
    public static void main(String[] args) {
        // Crear un scanner
        Scanner sc = new Scanner(System.in);
        
        // Pedimos la cantidad de numeros
        int nums = safeInt(sc, "Ingrese la cantidad de elementos a digitar: ");
        // Crear el arreglo de almacenamiento
        int[] arr = new int[nums];
        // Loop para pedir cada numero
        for(int i = 0; i < nums; i++) {
            System.out.printf("Ingrese el elemento %d: ", i + 1);
            arr[i] = safeInt(sc, "");
        }
        
        // Imprimimos la suma del arreglo
        System.out.printf("La suma del arreglo es %d.", sumArray(arr));
    }
}
