import java.util.Scanner;

class Ans{
 public 
    int check_appearance(int arr[],int size,int element,int start_index){
      int index=-1;
      for(int i=start_index;i<size;i++){
            if(arr[i]==element){
                index=i;
                break;
            }
      }
      return index;
    }

}
public class A7{
  public static void main(String []arg){
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter size of Array :");
    int size=sc.nextInt();
    int arr[]=new int[size];
    System.out.print("Enter element of Array :");
    for(int i=0;i<size;i++){
          arr[i]=sc.nextInt();
    }
    Ans s = new Ans();
    int index1=s.check_appearance(arr,size,10,0);
    if(index1==-1){
        System.out.println("Condition not satisfied");
    }
    else{
        int index2=s.check_appearance(arr,size,20,index1+1);
        if(index2==-1){
            System.out.println("Condition not satisfied");
        } 
        else{
            System.out.println("Condition satisfied");
        }
    }
  }
}
