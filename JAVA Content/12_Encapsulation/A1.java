class human{
    private int age=11;
    private String name="ashutosh";

    public int getage(){
        return age;
    }

    public void setage(int a){
        age=a;
    }

    public String getname(){
        return name;
    }
    
    public void setname(String s){
        name=s;
    }
}

public class A1{
  public static void main(String []arg){
   human OBJ=new human();
   
   OBJ.setage(13);
   OBJ.setname("VISHAL");

   int a=OBJ.getage();
   String s=OBJ.getname();

   System.out.println(a);
   System.out.println(s);

  }

}