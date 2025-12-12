
class Shape {
    public void print() {
        System.out.println("This is shape");
    }
};

class Rectangle extends Shape {
    public void print() {
        System.out.println("This is rectangular shape");
    }
};

class Circle extends Shape {
    public void print() {
        System.out.println("This is circular shape");
    }
};

class Square extends Rectangle {
    public void print() {
        System.out.println("Square is a rectangle");
    }
}

public class A5{
    public static void main(String[] arg) {
       Square s = new Square();
       s.print();
    }
}
