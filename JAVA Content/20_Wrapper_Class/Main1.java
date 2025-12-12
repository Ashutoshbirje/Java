
public class Main1{

    public static void main(String arg[]){
     
		int a = 7;
		Integer b = 8;
		Integer c = new Integer(a); // auto boxing 
		Integer d = a;// auto boxing 
        int e = b.intValue(); // auto unboxing
 
        String s = "12";
		int num = Integer.parseInt(s);
		System.out.println(num);
    }
}

// # Wrapper Class 

// --> Every primitive type has class which extendes object class 

// # Auto boxing 

// --> Storing primitive type in object type 

// # Auto-unboxing 

// --> Storing object type in primitive type  