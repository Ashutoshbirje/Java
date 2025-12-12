class Calculater{
   // class variable
     int a;
   // class method
     public int add(int n1,int n2)
     {
      return n1+n2;
     }
}

public class Clas_s1{
  public static void main(String []arg){
     int num1=3;
     int num2=0;
     Calculater sum=new Calculater();
     int result=sum.add(num1,num2);
     System.out.println("The sum of "+num1+" and "+num2+" is "+result);
  }
}