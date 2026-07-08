package taskprogram;

import java.util.Scanner;

public class Lastdigit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        
        int lastDigit = number % 10;
        int withoutLastDigit = number / 10;
        
        System.out.println("The last digit is: " + lastDigit);
        System.out.println("Number without last digit: " + withoutLastDigit);
        
        scanner.close();
    }
}
