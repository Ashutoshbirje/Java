import java.util.Scanner;

public class A2{
  public static void main(String []arg){
    // string declaration

    // 1) User Input
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Your Name : ");
    String name0=sc.next();
    System.out.println(name0);

    // 2) Inbuilt
    String name1="INDIA ";
    System.out.println(name1);
     
    String name2=new String("CHINA");
    System.out.println(name2);

    // Concatination 
    // Method 1
    System.out.println("MADE IN "+name2);
    // Method 2
    System.out.println(name1.concat(name2));
 
    // length of string
    System.out.println("The length of string "+name1+" is :"+name1.length());

    // to change case
    String name3="ASHUTOSH";
    System.out.println(name3);
    System.out.println(name3.toLowerCase());
    String name4="ashutosh";
    System.out.println(name4);
    System.out.println(name4.toUpperCase());

    
    // to check first occurance of word in a string
    String name5="I love my India";
    System.out.println(name5.indexOf("love"));

    // character at particular location -> 0 based indexing
    System.out.println(name5.charAt(0));
    
    // Returns the Unicode of the character at the index
    System.out.println(name5.codePointAt(0));

    // Check whether a string contais a sequence of character
    System.out.println(name5.contains("my"));
    
    // compare two string and return true if the string are equal and false if not
    String name6="ASHUTOSH";
    System.out.println(name6.endsWith("H"));
    System.out.println(name6.startsWith("H"));

    // check for two string are equal or not
    String name7="ashutosh";
    System.out.println(name7.equals(name6));
    System.out.println(name7.equalsIgnoreCase(name6));
   
    // Check whether a string is empty or not
    String name8="";
    System.out.println(name8.isEmpty());

    // Changing value of string
    String name9="";
    name2 = name2 + " PAKISTAN ";
    name9 = name1 + name2; 
    System.out.println(name9);

    // To converts the string to a new character array
    System.out.println(name6.toCharArray());

 
  }
}