public class A1{
  public static void main(String []arg){

    // Declartion 1
    int Arr1[]={1,2,3,4};
    System.out.print(Arr1[0]+" ");
    System.out.print(Arr1[1]+" ");
    System.out.print(Arr1[2]+" ");
    System.out.println(Arr1[3]+" ");
    for(int i=0;i<4;i++){
        System.out.println(Arr1[i]+" ");
    }
    
    // Declartion 2
    int Arr2[]=new int[4]; // default intilize to zero 
    Arr2[0]=4;
    Arr2[1]=3;
    Arr2[2]=2;
    Arr2[3]=1;
    System.out.print(Arr2[0]+" ");
    System.out.print(Arr2[1]+" ");
    System.out.print(Arr2[2]+" ");
    System.out.print(Arr2[3]+" ");
     
    // Declartion 3
    int []Arr3={1,2,3,4};
    for(int i=0;i<4;i++){
      System.out.println(Arr3[i]+" ");
    }
  }
}
