
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 12241
 */
public class FormulaRecursivaUno {
    public class Main {
    
    public static long f(int n) {
        if (n <= 5) {
            return 1;
        } else {
            return f(n - 2) * 5;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println(f(n));
        sc.close();
    }
}
}
