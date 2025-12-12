import java.util.Scanner;

public class A2{
  public static void main(String []arg){

     Scanner sc=new Scanner(System.in);

     System.out.print("1) Enter DATA(int) : ");
     int a=sc.nextInt();
     System.out.println(" int "+a);

     System.out.print("2) Enter DATA(byte) : ");
     byte A1=sc.nextByte();
     System.out.println(" byte "+A1);

     System.out.print("3) Enter DATA(short) : ");
     short A2=sc.nextShort();
     System.out.println(" short "+A2);
     
     System.out.print("4) Enter DATA(long) : ");
     long A3=sc.nextLong();
     System.out.println(" long "+A3);

     System.out.print("5) Enter DATA(float) : ");
     float b=sc.nextFloat();
     System.out.println(" float "+b);

     System.out.print("6) Enter DATA(Double) : ");
     Double B1=sc.nextDouble();
     System.out.println(" Double "+B1);

     System.out.print("7) Enter DATA(char) : ");
     char c=sc.next().charAt(0);
     System.out.println(" Char"+c);

     System.out.print("8) Enter DATA(String) : ");
     String C1=sc.next();
     System.out.println(" String "+C1);

     System.out.print("9) Enter DATA(Boolean) : ");
     boolean d=sc.nextBoolean();
     System.out.println(" Boolean "+d);  
     
  }
}
