class Student {
    int rollno;// instance variable  
    String name;
    static String college = "WCE";// static variable

    Student(int r, String n) {
        rollno = r;
        name = n;
    }

    static void change() {
        college = "WCE Sangli";
    }

    // method to display the values
    void display() {
        System.out.println(rollno + " " + name + " " + college);
    }
}

public class A4 {
    public static void main(String args[]) {
        Student s1 = new Student(111, "ABC");
        Student s2 = new Student(222, "XYZ");
        Student.college = "WCE Sangli";
        s1.display();
        s2.display();
    }
}