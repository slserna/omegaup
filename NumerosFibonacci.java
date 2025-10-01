
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 12241
 */
public class NumerosFibonacci {
    
public class Main {

    static final int MOD = 2017;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        sc.close();

        if (n == 1 || n == 2) {
            System.out.println(1);
        } else {
            System.out.println(fibModulo(n));
        }
    }

    static int fibModulo(long n) {
        int[][] base = {{1, 1}, {1, 0}};
        int[][] result = matrixPower(base, n - 1);  // F_n = result[0][0]

        return result[0][0] % MOD;
    }

    static int[][] matrixPower(int[][] mat, long power) {
        int[][] result = {{1, 0}, {0, 1}};  // matriz identidad

        while (power > 0) {
            if (power % 2 == 1) {
                result = multiply(result, mat);
            }
            mat = multiply(mat, mat);
            power /= 2;
        }

        return result;
    }

    static int[][] multiply(int[][] a, int[][] b) {
        int[][] c = new int[2][2];
        c[0][0] = (int)(((long)a[0][0]*b[0][0] + (long)a[0][1]*b[1][0]) % MOD);
        c[0][1] = (int)(((long)a[0][0]*b[0][1] + (long)a[0][1]*b[1][1]) % MOD);
        c[1][0] = (int)(((long)a[1][0]*b[0][0] + (long)a[1][1]*b[1][0]) % MOD);
        c[1][1] = (int)(((long)a[1][0]*b[0][1] + (long)a[1][1]*b[1][1]) % MOD);
        return c;
    }
}
}
