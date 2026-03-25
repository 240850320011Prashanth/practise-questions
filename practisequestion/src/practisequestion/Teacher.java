package practisequestion;

public class Teacher extends Person {
  int empid;
  int sub;
  int basicpay;
  
  
  
	public Teacher(String name, int age, int empid, int sub, int basicpay)
	{
	super(name, age);
	this.empid = empid;
	this.sub = sub;
	this.basicpay = basicpay;
    }

   public void calculateNetPay(){
	   
   }
  public  void display()
   {
	  super.display();
	   
   }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
