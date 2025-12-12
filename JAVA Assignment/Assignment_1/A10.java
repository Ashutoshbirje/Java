public class A10{
    int a;
    float b;
  public   
   A10(){
    //Default constructors
      a=10;
      b=3.14f;
   } 
   A10(int x,float y){
    // Parameterized constructors 
      a=x;
      b=y;
   }
   A10(A10 x){
    // copy constructors
     a=x.a;
     b=x.b;
   }
   void display(){
    System.out.println("The value of x is :"+a);
    System.out.println("The value of y is :"+b);
   }
    public static void main(String []arg){
    A10 a = new A10();
    A10 b = new A10(2,2.9f);
    A10 c = new A10(b);
    a.display();
    b.display();
    c.display();
  }
}