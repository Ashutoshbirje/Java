abstract class Bike
{
  // abstract method only belongs to abstact class 
  abstract void run();
}

class Main_1 extends Bike{

	void run()
	{
		System.out.println("running safely");
	}
	public static void main(String args[])
	{
		Bike obj=new Honda4();
		obj.run();
	}
}

