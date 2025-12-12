public class if_elseif_else{
  public static void main(String []arg){
    int x=5;
    int y=7;
    int z=9;
    if(x>y && x>z){
        System.out.println(x);
    }
    else if(x<y && y>z){
        System.out.println(y);
    }
    else{
        System.out.println(z);
    }
  }
}
