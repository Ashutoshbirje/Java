class A{
    public A(){
        System.out.println("obj created");
    }
    public void show(){
        System.out.println("IN A show");
    }
};

public class A1{
  public static void main(String []arg){
    //   A obj =new A(); //--> create an object
    //   obj.show();     //

    // Reffrence creation -->  we are not cretating any data in stack
       A obj;
       obj =new A();   //--> create an object
       obj.show();     //
    
    // anonomous object  --> ONE TIME USE
      new A().show();
    
  }
}