
class A {

    int age;

    public void show() {
        System.out.println("In show");
    }

    class B {

        public void config() {
            System.out.println("In config B");
        }
    }

    static class C {

        public void config() {
            System.out.println("In config C");
        }
    }

}

public class Main_1 {
    public static void main(String[] args) {
        A obj = new A();
        obj.show();
        
        A.B obj1 = obj.new B();
        obj1.config();
        
        A.C obj2 = new A.C();
        obj2.config();
        
    }
}
