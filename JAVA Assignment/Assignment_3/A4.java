import java.util.Scanner;

public class A4 {
    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter you speed : ");
        int sp = sc.nextInt();
        final int speed = 100;
        if (sp > speed) {
            System.out.println("ALERT : SPEED LIMIT EXCEED");
        } else {
            System.out.println("SAFE SPEED");
        }
    }
}
