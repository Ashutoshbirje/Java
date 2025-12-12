
abstract class A{
  public abstract void show();
  public abstract void config();
}

interface B{
  // All variable are by default static and final 
  int age=44;
  String name="Mumbai";

  // All method are by default public abstract 
  public abstract void show();
  void config();
}  

class C implements B{

    @Override
    public void show() {
        System.out.println("In C show");
    }

    @Override
    public void config() {
        System.out.println("In C config");
    }
   
}

public class Main_3 {
  public static void main(String[] args) {
    // We can not initialize inteface 
    // B obj = new B() // Error 

     B obj = new C();
     obj.show();
     obj.config();
     System.out.println(B.name);
     
  }    
}
