import java.util.*;

class Main {
    public static int sumArray(int[] arr) {
        int s = 0;
        for(int i = 0; i < arr.length; i++) {
            s += arr[i];
        }
        return s;
    }
    public static void main(String[] args) {
        int[] hola = {1, 2, 3, 4, 5};
        System.out.printf("La suma del arreglo es %d", sumArray(hola));
    }
}
