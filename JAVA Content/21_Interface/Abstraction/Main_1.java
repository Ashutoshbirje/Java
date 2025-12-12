// interface 
//--> used to achive abstraction and multiple inheritance
//--> collection of abstract method 
//--> define as class with abstract method and final field

interface printable{
    void print();
}

public class Main_1 implements printable{
    public void print(){
        System.out.println("Hello");
    }
    public static void main(String[] args) {
        Main_1 obj=new Main_1();
        obj.print();
    }
}
