// data type
/* 

   data type   size
   Boolean
   boolean      1 bit
   
   Character
   char         2 byte (UNICODE)

   Integer
   byte         1 byte
   short        2 byte
   int          4 byte 
   long         8 byte
   
   Float 
   float        4 byte
   double       8 byte (Default)

 */

public class Data_type{
  public static void main(String []arg){
     int num1=9;
     byte num2=127;
     short num3=233;
     long num4=2344l;

     float num5=5.6f; // Int convert into float 
     double num6=5.6d;

     char char1='a';
     String str="ashutosh";

     boolean cnd=true; // Only takes true or false 
 
     System.out.println(num1+num2+num3+num4+num5+num6);
     System.out.println(char1);
     System.out.println(str);
     System.out.println(cnd);

    //  ----------------------------------------
     int num7 = 0b101;
     int num8 = 0x7E;
     int num9 = 1000000;
     int num10 = 1_00_00_000;
     System.out.println(num7);
     System.out.println(num8);
     System.out.println(num9);
     System.out.println(num10);

    //  ----------------------------------------
    // Type conversion 
    byte a = 125;
    int b = a;
    System.out.println(b);

    // Type casting 
    int A = 12;
    // byte B = A;  --> Error 
    byte B = (byte)A; // --> Modulas conversion %256
    System.out.println(B);
    
    // Type promotion 
    byte c=12;
    byte d=12;
    int data = c*d;
    System.out.println(data);
    

  }
}
