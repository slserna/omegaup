
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 12241
 */
public class SumaElementosDeArr {
    public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Leer el tamaño del arreglo
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Leer los elementos del arreglo
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Calcular la suma
        int suma = 0;
        for (int i = 0; i < n; i++) {
            suma += arr[i];
        }

        // Imprimir el resultado
        System.out.println(suma);

        sc.close();
    }
}
}
