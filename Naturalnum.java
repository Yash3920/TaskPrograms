package taskprogram;

import java.util.Scanner;

public class Naturalnum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a  start number : ");
        int n = scanner.nextInt();
        
        System.out.print("Enter a end number : ");
        int m = scanner.nextInt();
       
       for (int i = n; i <= m; i++) {
            System.out.print(i + " ");
        }
        scanner.close();
    }
}
