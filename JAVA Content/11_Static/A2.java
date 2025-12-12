class Mobile {

    // instance variable
    String brand;
    int prize;

    // static variable
    static String name;

    // instant method
    public void print() {
        System.out.println(brand + " : " + prize + " : " + name);
    }

    // static method
    public static void print1(){
        System.out.println("In static method");
        // WE ARE NOT ALLOWED TO USE NON-STATIC VARIABLE INSIDE THE STATIC METHOD
        // System.out.println(brand + " : " + prize + " : " + name);
    }

    // static method
    public static void print2(Mobile OBJ){
        System.out.println("In static method");
        System.out.println(OBJ.brand + " : " +OBJ.prize + " : " + name);
    }

    // To initilize the instance variable
    // Constructor
    Mobile(){
        // every time initilization of instance var is needed

        brand="oppo";
        prize=23;

        // in case of static variable it is diffrent
        // name="MOBILE";

        System.out.println("In constructor block");
    }

    // Static block --> called only once  --> first call for static block 
    static{
        name="MOBILE";
        System.out.println("In static block");
    }

}

public class A2 {
    // If we can not define the static for main method the
    // at that time we have to first declare obj of A1 in main method
    public static void main(String[] arg) {

        // Class loads && object are initilization 
        // Class loads with calling to static block 

        Mobile OBJ = new Mobile();
        OBJ.brand = "vivo-8";
        OBJ.prize = 12333;
        // OBJ.name = "Smart Phone";
        Mobile.name="Smart Phone";

     
        // Static variable are called with class name / obj name 
        // Mobile OBJ2 = new Mobile();
   
        Mobile.print1();


    }
}
