
import java.util.Arrays;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 12241
 */
public class CalculoDeMediana {
    public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int N = sc.nextInt();
        int[] A = new int[N];
        
        for (int i = 0; i < N; i++) {
            A[i] = sc.nextInt();
        }
        
        // Copia para ordenar
        int[] sorted = A.clone();
        Arrays.sort(sorted);
        
        // Mediana es el del medio
        int medianValue = sorted[N / 2];
        
        // Buscar índice original
        int medianIndex = -1;
        for (int i = 0; i < N; i++) {
            if (A[i] == medianValue) {
                medianIndex = i;
                break;
            }
        }
        
        System.out.println(medianValue + " " + medianIndex);
    }
}
}
