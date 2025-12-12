// Type of error
// 1) syntex error   (programmer)
// 2) logical error  (programmer)
// 3) runtime error  (user)

// 0bject --> Throwable --> (Expection & Error) --> other 

// throw object_of_exception 

// Custom exception 

// public class java_01{
//     public static void main(String args[])
//     {
//     int a,b,c;
//     try{
//     a=10; b=0;
//     c=a/b;
//     System.out.println(c);
//     }
//     catch(ArithmeticException e)
//     {
//     System.out.println("Division by 0 is not possible");
//     }
    
//     System.out.println ("End of the program");
//     }
// }    

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class java_01 {

    public static void main(String[] args) {
        String inputFile = "input.txt";
        String outputFile = "output.txt";
        int bufferSize = 30;
        byte[] buffer = new byte[bufferSize];
        int bytesRead;

        try (FileInputStream inputStream = new FileInputStream(inputFile);
             FileOutputStream outputStream = new FileOutputStream(outputFile)) {

            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            System.out.println("File read and write operation completed successfully.");

        } catch (IOException e) {
            System.err.println("Error reading or writing file: " + e.getMessage());
        }
    }
}