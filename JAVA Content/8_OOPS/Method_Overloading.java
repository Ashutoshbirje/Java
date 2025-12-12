class Calculater{
    // class variable
       int a;
    // class method
       public int add(int n1,int n2)
       {
        return n1+n2;
       }
       public int add(int n1,int n2,int n3)
       {
        return n1+n2+n3;
       }
       public float add(float n1,int n2)
       {
        return n1+n2;
       }
  }
  
  public class Method_Overloading{
    public static void main(String []arg){
       float num1=3.6f;
       int num2=0;
       Calculater sum=new Calculater();
       float result=sum.add(num1,num2);
       System.out.println("The sum of "+num1+" and "+num2+" is "+result);
    }
  }