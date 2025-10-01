/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
 import java.util.Scanner;
/**
 *
 * @author 12241
 */
public class EnterosPorParidad {
   
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int N = scanner.nextInt();

        int[] numeros = new int[N];
        for (int i = 0; i < N; i++) {
            numeros[i] = scanner.nextInt();
        }

        int P = scanner.nextInt();
        boolean primero = true;

        for (int i = 0; i < N; i++) {
            if (P == 0 && numeros[i] % 2 == 0) {
                
                if (!primero) {
                    System.out.print(" ");
                }
                System.out.print(numeros[i]);
                primero = false;
            } else if (P == 1 && numeros[i] % 2 != 0) {
                if (!primero) {
                    System.out.print(" ");
                }
                System.out.print(numeros[i]);
                primero = false;
            }
        }

        System.out.println();
        scanner.close();
    }
}
}
