class student{
   String name;
   int ID;
   long PRN;
};

public class A4{
  public static void main(String []arg){

        student s1=new student();
        s1.name="ASHUTOSH";
        s1.ID=123;
        s1.PRN=22510057;
        student s2=new student();
        s2.name="VISHAL";
        s2.ID=124;
        s2.PRN=22510056;
        student s3=new student();
        s3.name="VEDPRAKASH";
        s3.ID=125;
        s3.PRN=22510083;

        student std[]=new student[3];
        std[0]=s1;
        std[1]=s2;
        std[2]=s3;

        for(int i=0;i<std.length;i++){
            System.out.println(std[i].ID);
            System.out.println(std[i].PRN);
            System.out.println(std[i].name);
        }
        
        //Enhance for loop
        for(student n:std){
            System.out.println(n.ID);
            System.out.println(n.PRN);
            System.out.println(n.name);
        }
  }
}
