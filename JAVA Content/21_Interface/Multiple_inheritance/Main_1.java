interface printable{
    void print();
}

interface showable{
    void show();
}

public class Main_1 implements printable, showable {
    public void print(){
        System.out.println("Hello");
    }
    public void show(){
        System.out.println("Welcome");
    }
    public static void main(String[] args) {
        Main_1 obj = new Main_1();
        obj.print();
        obj.show();
    }
}
