// Enum Extends enum class 
enum Status{
  Running, Failed, Pending, Success
}

enum Laptop{
    Macbook(100), HP(10), DELL(20);

    private int price;

    private Laptop(int price){
        this.price = price;
    }

    private Laptop(){
        this.price = 500;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    
}
public class Main_1 {
    public static void main(String[] args) {
        int i=5;
        Status s = Status.Running;
        System.out.println(s);
        System.out.println(s.ordinal());

        Status[] arr = Status.values();
        System.out.println(arr[0]);
        
        for(Status j : arr){
           System.out.println(j+" "+j.ordinal());
        }

        Laptop lap = Laptop.Macbook;
        System.out.println(lap + " : "+lap.getPrice());

        for(Laptop lap1 : Laptop.values()){
           System.out.println(lap1 + " : "+lap1.getPrice());
        }

    }
}
