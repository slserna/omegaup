/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
 import java.util.Scanner;
/**
 *
 * @author 12241
 */
public class SumaElementosOpuestos {
   

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Leer el tamaño del arreglo
        int n = sc.nextInt();

        // Crear y llenar el arreglo
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Calcular las sumas de los elementos opuestos
        for (int i = 0; i < n / 2; i++) {
            int suma = arr[i] + arr[n - 1 - i];
            System.out.print(suma);
            if (i < n/2 - 1) {
                System.out.print(" ");
            }
        }

        sc.close();
    }
}
}
