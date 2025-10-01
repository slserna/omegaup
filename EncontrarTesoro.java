/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
    import java.util.Scanner;
/**
 *
 * @author 12241
 */
public class EncontrarTesoro {


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Leer matriz 3x3
        int[][] matriz = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = sc.nextInt();
            }
        }

        // Extraer diagonales
        int[] principal = new int[3];
        int[] secundaria = new int[3];

        for (int i = 0; i < 3; i++) {
            principal[i] = matriz[i][i];           // diagonal principal
            secundaria[i] = matriz[i][2 - i];      // diagonal secundaria
        }

        // Verificar si son iguales
        boolean iguales = true;
        for (int i = 0; i < 3; i++) {
            if (principal[i] != secundaria[i]) {
                iguales = false;
                break;
            }
        }

        // Imprimir resultado
        if (iguales) {
            System.out.println("Tesoro encontrado");
        } else {
            System.out.println("Sigue buscando");
        }

        sc.close();
    }
}
}
