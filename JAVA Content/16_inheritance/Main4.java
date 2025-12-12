// Dynamic Method Dispatch : Run time polymorphisum
class A{
    public void show(){
        System.out.println("in A Show");
    }
}

class B extends A{
    public void show(){
        System.out.println("in B Show");
    }
}

class C extends A{
    public void show(){
        System.out.println("in C Show");
    }
}

class Main4{
    public static void main(String[] args) {
        System.out.println("Hello");
        // reffrence of super class and object of sub class 
        A obj = new B();
        obj.show();

        obj = new B();
        obj.show();

        obj = new C();
        obj.show();
    }
}