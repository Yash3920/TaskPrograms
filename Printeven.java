package taskprogram;

import java.util.Scanner;

public class Printeven {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a start number: ");
        int n = scanner.nextInt();
        
        System.out.print("Enter an end number: ");
        int m = scanner.nextInt();
        
        for (int i = n; i <= m; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
    }
}