class rectangle{
    int width,breath;
    rectangle(int a,int b){
         width=a;
         breath=b;
    }
    int Area_rect(){
        return width*breath;
    }
}


public class Clas_s2 {
    public static void main(String[] args) {
        rectangle rt=new rectangle(21, 3);
        int area=rt.Area_rect();
        System.out.println("The area of rectangle is : "+area);
    }
}
