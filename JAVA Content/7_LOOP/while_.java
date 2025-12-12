public class while_ {
  public static void main(String[] arg) {
    // int i = 0;
    // while (i <= 4) {
    //   System.out.print(i + " ");
    //   i++;
    // }

    int k = 0;
    while (k <= 4) {
      int j = 0;
      while (j <= 4) {
        System.out.println(j +" "+k);
        j++;
      }
      k++;
    }
  }
}
