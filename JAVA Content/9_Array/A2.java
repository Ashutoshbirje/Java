public class A2{
  public static void main(String []arg){
    int Arr[][]=new int[3][4];
    for(int i=0;i<3;i++){
        for(int j=0;j<4;j++){
          Arr[i][j] = (int)(Math.random()*10);
        }   
    }
    for(int i=0;i<3;i++){
        for(int j=0;j<4;j++){
         System.out.print(Arr[i][j]+" ");
        } 
        System.out.println();
    }
    //Optimize
    for(int n[]:Arr){
        for(int m:n){
            System.out.print(m+" ");
        }
        System.out.println();
    }
  }
}
