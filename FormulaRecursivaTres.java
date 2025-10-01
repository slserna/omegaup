
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 12241
 */
public class FormulaRecursivaTres {
    public class Main {

    public static long f(int n) {
        if (n <= 5) {
            System.out.println(1);
            return 1;
        } else {
            long prev = f(n - 2);
            long current = prev * 5;
            System.out.println(current);
            return current;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        f(n);
        sc.close();
    }
}
}
