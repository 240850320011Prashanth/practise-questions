package practisequestion;

public class Person
{ 
	public String name;
	public int age;

	public Person(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	
	public String getName()
	{
		return name;
	}
	public int Age()
	{
		return age;
	}
	public void display()
	{
		System.out.println(name+"  "+age);
	}
	

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Person p =new Person("prashanth",24);
				
		p.Age();
		p.getName();
		//p.display();

	}

}
