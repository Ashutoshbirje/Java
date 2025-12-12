import java.util.jar.Attributes.Name;

public class A1{
  public static void main(String []arg){

      // string declaration
      String name1=" Vishal ";
      System.out.println(name1);
      
      String name2=new String(" Ashutosh ");
      System.out.println(name2);

      // char ch={'A','S','H','U','T','O','S','H'};
      // String name6=new String(ch);
      // System.out.println(name6);  

      // Concatination 
      System.out.println(name2 + " Birje ");
      System.out.println(name1.concat(name2));
  
      // character at particular location -> 0 based indexing
      System.out.println(name2.charAt(0));

      // Changing value of string
      String name3="";
      name2 = name2 + " Birje ";
      name3 = name1 + name2; 
      System.out.println(name3);

      // About stack and Heap
      // Strings are immutable in nature 

      // string length
      String name4="Shriram";
      System.out.println("The length of string is :" + name4.length());
       
      // to change case
      System.out.println(name4.toLowerCase());
      System.out.println(name4.toUpperCase());

      // to check first occurance of word in a string
      String name5="I love my India";
      System.out.println(name5.indexOf("love"));
  
  }
}