
// Parent -> child
// Super  -> Sub
// Base   -> Derived

class A {
    public int add(int a, int b) {
        return a + b;
    }
    
    public int sub(int a, int b) {
        return a - b;
    }
};

// single inheritance
class B extends A {
    public int multi(int a, int b) {
        return a * b;
    }
    
    public int divi(int a, int b) {
        return a / b;
    }
};

// multilevel inheritance
class C extends B {
    public int REM(int a, int b) {
        return a%b;
    }
};

public class A1 {
    public static void main(String[] arg) {
        A obj=new A();
        int a=obj.add(1,2);
        int b=obj.sub(5,4);
        System.out.println(a+"  "+b);

        B obj1=new B();
        int e=obj1.add(1,2);
        int f=obj1.sub(5,4);
        int g=obj1.multi(1,2);
        int h=obj1.divi(5,4);
        System.out.println(e+"  "+f+"  "+g+"  "+h);

    }
}
