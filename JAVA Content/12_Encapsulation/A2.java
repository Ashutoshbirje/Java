class human{
    private int age=11;
    private String name="ashutosh";
    // right click --> source action --> select --> select --> OK
    public int getAge(){
        return age;
    }
    
    // passing obj as refrence
    public void setAge(int age,human obj) {
        obj.age = age;
    }
    public String getName() {
        return name;
    }
    // using this keyword
    public void setName(String name) {
        this.name = name;
    }
}

public class A2{
  public static void main(String []arg){
   human OBJ=new human();
   OBJ.setAge(0,OBJ);
   OBJ.setName("ashu");
   System.out.println(OBJ.getAge()+" : "+OBJ.getName());
  }
}
