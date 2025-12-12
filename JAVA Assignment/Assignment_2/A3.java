public class A3{
    public static void main(String []arg){
      // Mutable string 
      // We are able to change value of string in heap
      // can be implement by using StringBuffer
      StringBuffer sc= new StringBuffer("ashutosh");
      System.out.println(sc);
  
      // initial capacity of stringBuffer is always 16 
      System.out.println(sc.capacity());
     
      sc.append("Ashu");
      System.out.println(sc);
      
      // to convert stringbuffer data into string format
      String s=sc.toString();
      System.out.println(s);
  
      // to delete data on particular index
      sc.deleteCharAt(3);
      System.out.println(sc);
  
    }
  }