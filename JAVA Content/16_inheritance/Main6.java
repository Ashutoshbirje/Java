
class A {
    public void show1(){
        System.out.println("in A show");
    }
}

class B extends A{
    public void show2(){
        System.out.println("in B show");
    }
}

public class Main6 {
    public static void main(String[] args) {
        // double d = 4.5d;
        // int a = (int)d;
        
        // A  obj = new A();
        // obj.show1();

        // A  obj = new B();
        // obj.show1();
        
        // UPCASTING 
         A  obj = (A) new B(); 
         obj.show1();
        
        // DOWNCASTING 
         B obj1 = (B) obj; 
         obj1.show2();
    }
}

