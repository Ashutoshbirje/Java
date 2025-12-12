public class A1 {
    
    private String name;
    private String college;

    public A1(){
        super();
    }

    public A1(String name, String college){
        super();
        this.name = name;
        this.college = college;
    }

    public String getName(){
        return name;
    }

    public String getCollege(){
        return college;
    }

    public void setName(String name){
        this.name = name;  
    }

    public void setCollege(String college){
        this.college = college;
    }

    public static void main(String[] args) {
        A1 student1 = new A1("ashutosh", "WCE");
        A1 student2 = new A1("ashutosh", "WCE");
        A1 student3 = new A1("ashutosh", "WCE");
    }

}
