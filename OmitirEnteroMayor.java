
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 12241
 */
public class OmitirEnteroMayor {
    
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Leer cantidad de elementos
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Leer la secuencia
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Encontrar el máximo
        int max = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // Contar cuántos quedan después de eliminar el máximo
        int contador = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] != max) {
                contador++;
            }
        }

        // Imprimir cantidad de elementos que quedan
        System.out.println(contador);

        // Imprimir los elementos restantes
        for (int i = 0; i < n; i++) {
            if (arr[i] != max) {
                System.out.print(arr[i]);
                if (--contador > 0) {
                    System.out.print(" ");
                }
            }
        }
        System.out.println();

        sc.close();
    }
}
}
