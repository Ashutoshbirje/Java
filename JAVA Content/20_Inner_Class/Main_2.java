import java.security.PublicKey;

class A{

    public void show(){
        System.out.println("IN A show");
    }
}

class B extends A{
    public void show(){
        System.out.println("IN B show");
    }
}

public class Main_2 {
    public static void main(String[] args) {
        
        // A obj = new B();
        // obj.show();
        // Anonymous Inner Class 
        A obj = new B()
        {
            public void show(){
                System.out.println("IN B show");
            }
        };
        obj.show();

    }
}
