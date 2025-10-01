
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 12241
 */
public class DivisionFactorial {
    public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        long result = 1; // Usamos long para números grandes
        for (int i = m + 1; i <= n; i++) {
            result *= i;
        }

        System.out.println(result);
        sc.close();
    }
}
}
