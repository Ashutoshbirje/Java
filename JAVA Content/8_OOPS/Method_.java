/**
 * InnerMethod_
*/

class Computer{
  public void playmusic(){
    System.out.println("HUM ter bin rahe nahi sakete....");
  }
  public int Fund(int n){
    if(n>10){
        playmusic();
        return 1;
    }
    else{
        return 0;
    }
  } 
}

public class Method_{
  public static void main(String []arg){
    Computer obj=new Computer();
    int a=obj.Fund(17);
    if(a==0){
        System.out.println("LESS AMOUNT");
    }
  }
}