import java.util.Scanner;

class factorial{
 public int facto(int n){
    if(n==1 || n==0){
        return 1;
    }
    return n*facto(n-1);
 }
};

public class A8{
  public static void main(String []arg){
    factorial f=new factorial();
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter number to calculate factorial :");
    int a=sc.nextInt();
    int b=f.facto(a);
    System.out.println("The factorial of "+a+" is "+b);
  }
}
