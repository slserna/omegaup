
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 12241
 */
public class JuegoDelGato {
    public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Leer tablero 3x3
        char[][] tablero = new char[3][3];
        for (int i = 0; i < 3; i++) {
            String linea = sc.next();
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = linea.charAt(j);
            }
        }

        String resultado = verificarGanador(tablero);
        System.out.println(resultado);

        sc.close();
    }

    // Función para verificar ganador
    public static String verificarGanador(char[][] t) {
        // Revisar filas
        for (int i = 0; i < 3; i++) {
            if (t[i][0] == t[i][1] && t[i][1] == t[i][2]) {
                if (t[i][0] == 'x') return "Roots!:D";
                if (t[i][0] == 'o') return "Velafloow 8)";
            }
        }

        // Revisar columnas
        for (int j = 0; j < 3; j++) {
            if (t[0][j] == t[1][j] && t[1][j] == t[2][j]) {
                if (t[0][j] == 'x') return "Roots!:D";
                if (t[0][j] == 'o') return "Velafloow 8)";
            }
        }

        // Revisar diagonales
        if (t[0][0] == t[1][1] && t[1][1] == t[2][2]) {
            if (t[0][0] == 'x') return "Roots!:D";
            if (t[0][0] == 'o') return "Velafloow 8)";
        }
        if (t[0][2] == t[1][1] && t[1][1] == t[2][0]) {
            if (t[0][2] == 'x') return "Roots!:D";
            if (t[0][2] == 'o') return "Velafloow 8)";
        }

        // Si nadie ganó
        return "Bailo Verta :S";
    }
}
}
