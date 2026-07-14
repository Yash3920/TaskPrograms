package taskprogram;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Readfile {
   public static void main(String[] args){
    try{
        FileInputStream fis = new FileInputStream("C:\\Yash\\writefile.txt");
        try {
            int ch = fis.read();
            System.out.print((char) ch);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    } catch (FileNotFoundException e) {
        System.out.println("File not found: " + e.getMessage());
    }
   }
}
