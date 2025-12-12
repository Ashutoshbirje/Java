
// super class
// every class in java extends the object class
class A extends Object{
  public A(){
    super();
    System.out.println("in A");
  }
  public A(int n){
    super();
    System.out.println("in A int");
  }
}

// sub class
class B extends A{
  public B(){
    super(); // --> default --> call the default constructor of super class
    System.out.println("in B");
  }
  public B(int n){
    //super(); // --> default --> call the default constructor of super class
    //super(1);// --. parameterized  --> call the parameterized constructor of super class
    this();// --> execute cons_ of same class
    System.out.println("in B int");
  }
}

public class A1{
  public static void main(String []arg){
    // EVERY CONS_ IN JAVA HAS METHOD CALLED AS SUPER
 
    // A obj0=new A(); // call for default constructor
    // A obj1=new A(1);

    // B obj2=new B(); // call for default constructor
    // B obj3=new B(1);

       B obj3=new B(1);
  }
}

// Naming convention
// Class and interface -> Calc ,Runable (Start with capital letter)
// Variable and method - mark ,show() (start with small letter)
// Constant - PIE , K; (entire word is in capital form)
// camelcase showMethod(); 
// snakecase show_method(); 



