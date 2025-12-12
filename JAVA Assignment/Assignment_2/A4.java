import java.util.Scanner;

public class A4{
  public static void main(String []arg){
    // string declaration

    // 1) User Input
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Your Name : ");
    String name0=sc.next();
    System.out.println(name0);

    // 2) Inbuilt
    String name1="INDIA ";
    System.out.println(name1);
     
    String name2=new String("CHINA");
    System.out.println(name2);
 
  }
}