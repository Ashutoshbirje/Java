abstract class Car {
    // abstract methods
    public abstract void drive();
    public abstract void brake();
    
    public void playMusic() {
        System.out.println("Play Music");
    }
}

class Wagnar extends Car {
    // there must be definition of abstract class in the child class 
    @Override
    public void drive() {
        System.out.println("Driving ...");
    }
    
    @Override
    public void brake() {
        System.out.println("Braking ...");
    }
}

public class Main_3 {
    public static void main(String arg[]) {
        Car obj = new Wagnar(); 
        obj.drive();
        obj.playMusic();
        obj.brake();

        // we vannot create object of abstract class 
        // Car obj1 = new Car();

    }
}
