
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 12241
 */
public class SumasCuadradas {
    public class Main {
  static int m = 0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int N = sc.nextInt();
        int K = sc.nextInt();
        
        buscar(N, K, 1, 0);
        
        System.out.println(m);
        sc.close();
    }
    public static void buscar(int objetivo, int k, int inicio, int sum) {
        if (k == 0) {
            if (sum == objetivo) {
                m++;
            }
            return;
        }
        for (int i = inicio; i * i + sum <= objetivo; i++) {
            buscar(objetivo, k - 1, i, sum + i * i);
        }
    }
}
}
