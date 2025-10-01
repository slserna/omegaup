/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
  import java.util.Scanner;
/**
 *
 * @author 12241
 */
public class cuadrosSemimagicos {
  

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Leer tamaño de la matriz
        int n = sc.nextInt();
        int[][] matriz = new int[n][n];

        // Leer elementos de la matriz
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = sc.nextInt();
            }
        }

        // Suma de referencia = suma de la primera fila
        int target = 0;
        for (int j = 0; j < n; j++) {
            target += matriz[0][j];
        }

        boolean esSemiMagico = true;

        // Verificar filas
        for (int i = 0; i < n && esSemiMagico; i++) {
            int sumaFila = 0;
            for (int j = 0; j < n; j++) {
                sumaFila += matriz[i][j];
            }
            if (sumaFila != target) {
                esSemiMagico = false;
            }
        }

        // Verificar columnas
        for (int j = 0; j < n && esSemiMagico; j++) {
            int sumaCol = 0;
            for (int i = 0; i < n; i++) {
                sumaCol += matriz[i][j];
            }
            if (sumaCol != target) {
                esSemiMagico = false;
            }
        }

        // Verificar diagonal principal
        int sumaDiagP = 0;
        for (int i = 0; i < n; i++) {
            sumaDiagP += matriz[i][i];
        }
        if (sumaDiagP != target) {
            esSemiMagico = false;
        }

        // Verificar diagonal secundaria
        int sumaDiagS = 0;
        for (int i = 0; i < n; i++) {
            sumaDiagS += matriz[i][n - 1 - i];
        }
        if (sumaDiagS != target) {
            esSemiMagico = false;
        }

        // Imprimir resultado
        System.out.println(esSemiMagico ? 1 : 0);

        sc.close();
    }
}
}
