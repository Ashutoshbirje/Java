class Mobile {
    // instance variable (For every object those vairable are diffrent)
    String brand;
    int prize;

    // static variable (For every object those vairable are same) / (called with class name or obj name)
    static String name; 

    // instant method
    public void print() {
        System.out.println(brand + " : " + prize + " : " + name);
    }

    // static method
    public static void print1(){
        System.out.println("In static method");
        // WE ARE NOT ALLOWED TO USE NON-STATIC VARIABLE INSIDE THE STATIC METHOD
        // System.out.println(brand + " : " + prize + " : " + name); --> Error 
    }

    // static method
    public static void print2(Mobile OBJ){
        System.out.println("In static method");
        System.out.println(OBJ.brand + " : " +OBJ.prize + " : " + name);
    }
}

public class A1 {
    // If we can not define the static for main method the
    // at that time we have to first declare obj of A1 in main method
    public static void main(String[] arg) {
        Mobile OBJ = new Mobile();
        OBJ.brand = "vivo-8";
        OBJ.prize = 12333;
        // OBJ.name = "Smart Phone";
        Mobile.name="Smart Phone";

        Mobile OBJ1 = new Mobile();
        OBJ1.brand = "vivo-84";
        OBJ1.prize = 12555;
        // OBJ1.name = "Smart";
        Mobile.name="Smart";

        // OBJ1.name="I-phone";
        Mobile.name="Smart Phone";
        // static variable are called with class name
       
        OBJ.print();
        OBJ1.print();

        Mobile.print1();
    }
}
