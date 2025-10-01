/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
 import java.util.Scanner;
/**
 *
 * @author 12241
 */
public class BuscarYContar {
   

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Leer tamaño de la secuencia
        int n = sc.nextInt();

        // Leer la secuencia de n enteros
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Leer el número a buscar
        int x = sc.nextInt();

        // Contar cuántas veces aparece x
        int contador = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == x) {
                contador++;
            }
        }

        // Imprimir resultado
        System.out.println(contador);

        sc.close();
    }
}
}
