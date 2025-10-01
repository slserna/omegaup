/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author 12241
 */
public class VectorDominante {
    

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Leer número de elementos
        int n = sc.nextInt();
        sc.nextLine(); // Consumir salto de línea

        // Leer primera secuencia
        String[] linea1 = sc.nextLine().split(" ");
        int[] seq1 = new int[n];
        for (int i = 0; i < n; i++) {
            seq1[i] = Integer.parseInt(linea1[i]);
        }

        // Leer segunda secuencia
        String[] linea2 = sc.nextLine().split(" ");
        int[] seq2 = new int[n];
        for (int i = 0; i < n; i++) {
            seq2[i] = Integer.parseInt(linea2[i]);
        }

        // Comprobar si cada elemento de la primera secuencia es mayor que el de la segunda
        boolean todosMayores = true;
        for (int i = 0; i < n; i++) {
            if (seq1[i] <= seq2[i]) {
                todosMayores = false;
                break;
            }
        }

        // Imprimir resultado
        System.out.println(todosMayores ? 1 : 0);
    }
}
}
