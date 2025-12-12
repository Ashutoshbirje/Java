// final variable --> Stop value change
// final Method   --> Prevent Method Overrloading
// final class    --> Prevent inheritance

class Data1{
   int a = 2;
   public
    void show(){
        System.out.println("You are in the class : Base");
    } 
    // No overriding 
    final void Data(){
        System.out.println("a");
    }
}

// No further inheritance 
final class Data2 extends Data1{
   int a = 2;
   public
    void show(){
        System.out.println("You are in the class : Base");
    } 
}

public class Main1 {

    public static void main(String[] args) {
        final int a = 23;
        // a = 12; // Error 
        System.out.println(a);
    }
}

