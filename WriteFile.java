package taskprogram;


import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
public class WriteFile 
{
     public static void main(String[] args) 
     {
	        try 
	        {
	            FileOutputStream fos = new FileOutputStream("C:\\yash\\writefile.txt");
	            PrintWriter pw = new PrintWriter(fos);

	            pw.print("dora is very bad girl.");
	            pw.println();  

	            pw.flush();
	            
	            System.out.println("Data written successfully!");
	        } 
	        catch (FileNotFoundException e)
	        {
	            System.out.println("Exception occurred: File not found!");
	        }
	    }
}