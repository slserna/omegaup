
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 12241
 */
public class CuadroMagico {
    public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] tablero = new int[3][3];

        // Leer el tablero
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = sc.nextInt();
            }
        }

        boolean esMagico = true;

        // Verificar filas y columnas
        for (int i = 0; i < 3; i++) {
            int sumaFila = 0, sumaColumna = 0;
            for (int j = 0; j < 3; j++) {
                sumaFila += tablero[i][j];
                sumaColumna += tablero[j][i];
            }
            if (sumaFila != 15 || sumaColumna != 15) {
                esMagico = false;
                break;
            }
        }

        // Verificar diagonales si filas y columnas son correctas
        if (esMagico) {
            int diagonal1 = tablero[0][0] + tablero[1][1] + tablero[2][2];
            int diagonal2 = tablero[0][2] + tablero[1][1] + tablero[2][0];
            if (diagonal1 != 15 || diagonal2 != 15) {
                esMagico = false;
            }
        }

        // Imprimir resultado
        System.out.println(esMagico ? "SI" : "NO");
    }
}
}
