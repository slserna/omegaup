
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
public class CadenaPerfecta {
    public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String input = sc.nextLine();
        char[] chars = input.toCharArray();
        
        Arrays.sort(chars); // Ordenar alfabéticamente
        
        StringBuilder result = new StringBuilder();
        
        int count = 1;
        for (int i = 1; i <= chars.length; i++) {
            if (i < chars.length && chars[i] == chars[i - 1]) {
                count++;
            } else {
                result.append(count).append(chars[i - 1]);
                count = 1;
            }
        }
        
        System.out.println(result.toString());
    }
}
}
