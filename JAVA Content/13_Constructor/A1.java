class human{
    private int age;
    private String name;
    
    // Default constructor 
    public human(){
        age=12;
        name="YOUR_NAME";
    }

    // Parameterized constructor 
    public human(int a,String S){
        age=a;
        name=S;
    }
    
    // Copy constructor 
    public human(human obj){
        this.age=obj.age;
        this.name=obj.name;
    }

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

public class A1{
  public static void main(String []arg){

   human OBJ=new human();
   System.out.println(OBJ.getAge()+" : "+OBJ.getName());
  
   human OBJ1=new human(23,"vishal");
   System.out.println(OBJ1.getAge()+" : "+OBJ1.getName());

   human OBJ2=new human(OBJ1);
   System.out.println(OBJ2.getAge()+" : "+OBJ2.getName());

  }
}
