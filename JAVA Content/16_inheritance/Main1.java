class Employee {
    float salary = 40000;
}

class Main1 extends Employee {
    float bonus = 10000, total;

 public static void main(String args[])
 {
 Main1 p=new Main1();
 System.out.println("Programmer salary is:"+p.salary); 
 System.out.println("Bonus of Programmer is:"+p.bonus); 
 p.total=p.salary + p.bonus;
//  System.out.println(“Total Salary of Programmer is:"+p.total);

 }
}
