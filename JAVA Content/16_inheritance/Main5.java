class Laptop{
  String model;
  int price;

  public String toString(){
    return "Hello";
  }

  public boolean equals(Laptop curr){
    return curr.model == this.model &&  curr.price == this.price;
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((model == null) ? 0 : model.hashCode());
    result = prime * result + price;
    return result;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj)
        return true;
    if (obj == null)
        return false;
    if (getClass() != obj.getClass())
        return false;
    Laptop other = (Laptop) obj;
    if (model == null) {
        if (other.model != null)
            return false;
    } else if (!model.equals(other.model))
        return false;
    if (price != other.price)
        return false;
    return true;
  }

}

public class Main5 {
    public static void main(String[] args) {
       Laptop obj1 = new Laptop();
       obj1.model = "HP";
       obj1.price = 1000;
       
       System.out.println("obj : " + obj1);
       System.out.println("obj : " + obj1.toString());

       Laptop obj2 = new Laptop();
       obj2.model = "HP";
       obj2.price = 1000;
    
       System.out.println("obj : " + obj2);
       System.out.println("obj : " + obj2.toString());

       // On comparsion on two diffrent object they are not same even those value are same 
       System.out.println(obj1 == obj2);
       System.out.println(obj1.equals(obj2));

    }
}
