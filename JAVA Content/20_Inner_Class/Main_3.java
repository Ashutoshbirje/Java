abstract class A {
    public abstract void show();
}

class B extends A {
    @Override
    public void show() {
        System.out.println("In B show");
    }
}

@FunctionalInterface
interface InnerMain_3 {
      void show();
}

@FunctionalInterface
interface InnerMain_4 {
      void show(int a);
}

public class Main_3 {
    public static void main(String[] args) {

        // We can not create object of abstract class
        // A obj1 = new A(); // Error
        // obj1.show();

        // Solution 1
        A obj2 = new B();
        obj2.show();

        // Solution 2 (Anonymous Inner Class)
        A obj3 = new A() 
        {
            public void show() {
                System.out.println("In B show");
            }
        };
        obj3.show();

        // Lambda function (Functional interface)
        InnerMain_3 obj4 = () ->
        {
            System.out.println("In B show");
        };
        obj4.show();

        InnerMain_4 obj5 = (int a) ->
        {
            System.out.println("In B show");
        };
        obj5.show(6);
        
    }
}
