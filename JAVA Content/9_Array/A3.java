public class A3{
  public static void main(String []arg){
   // jagged array
   int nums[][] = new int[3][];

   nums[0] = new int[3];
   nums[1] = new int[2];
   nums[2] = new int[4];

   for(int i=0;i<nums.length;i++){
    for(int j=0;j<nums[i].length;i++){
       nums[i][j] = (int)(Math.random()*10);
       System.out.print(nums[i][j]+" ");
    }
    System.out.println();
   }

   // 3d array 
  }
}
