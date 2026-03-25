package practisequestion;

public class Car 
{
  private int price;
  private String model;
  private String brand;
  
 
  
	public Car(int price, String model, String brand) 
	{
	super();
	this.price = price;
	this.model = model;
	this.brand = brand;
   }
	
	

	public void Display() 
	{
		System.out.println(price+" "+model+" " +brand);
	}
	void pricecompare(Car othercar)
	{
		if(this.price > othercar.price)
			System.out.println(this .model+" " +"price is higher");
	}



	public static void main(String[] args) 
	{
		Car c=new Car(20000,"m2","volvo");
		Car c1=new Car(10000,"m1","volvo");
		c.Display();
		c1.Display();
		c.pricecompare(c1);

	}

}
