import java.util.Scanner;

class conversion {
  public void Sec_to_Hr(int a) {
    int b = (a / 3600);
    int c = (a % 3600);
    System.out.println(a + " seconds" + " is equal to " + b + " hours " + c + " seconds");
  }

  void Min_to_sec(int a) {
    int b = (a * 60);
    System.out.println(a + " miniute" + " is equal to " + b + " seconds");
  }
};

public class A3 {
  public static void main(String[] arg) {

    Boolean A = true;
    while (A) {
      System.out.println();
      System.out.println("/////////-----CONVERSION-----/////////");
      System.out.println("ENTER 1: SECONDS (sec) TO HOUR    (hr)");
      System.out.println("ENTER 2: MINUTE  (min) TO SECONDS (sec)");
      System.out.println("ENTER 3: EXIT");
      Scanner sc = new Scanner(System.in);
      int a = sc.nextInt();

      conversion s = new conversion();

      switch (a) {
        case 1:
          System.out.println();
          System.out.print("Enter seconds value : ");
          int b = sc.nextInt();
          s.Sec_to_Hr(b);
          break;
        case 2:
          System.out.println();
          System.out.print("Enter minute value : ");
          int d = sc.nextInt();
          s.Min_to_sec(d);
          break;
        case 3:
          A = false;
          break;
        default:
          System.out.println("Invalid case");
          break;
      }
    }

  }
}
