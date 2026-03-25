package practisequestion;

public class Student extends Person {
	private String name;
	private int rollno;
	private int mark1;
	private int mark2;
	private int mark3;
	
	
	public Student(String name, int age, String name2, int rollno, int mark1, int mark2, int mark3) {
		super(name, age);
		name = name2;
		this.rollno = rollno;
		this.mark1 = mark1;
		this.mark2 = mark2;
		this.mark3 = mark3;
	}
	public void Average()
	{
		int Avg=mark1+mark2+mark3/3;
		System.out.println("Average marks is "+Avg);
	}
	public void display()
	{
	 super.display();	
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub


	}

}
