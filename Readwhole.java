package taskprogram;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Readwhole {
   public static void main(String[] args){
    try{
        FileInputStream fis = new FileInputStream("C:\\Yash\\writefile.txt");
        try {
            int ch;
            while ((ch = fis.read()) != -1) {
                System.out.print((char) ch);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    } catch (FileNotFoundException e) {
        System.out.println("File not found: " + e.getMessage());
    }
   }
}
