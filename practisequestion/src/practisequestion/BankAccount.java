package practisequestion;
import java.util.*;

public class BankAccount {
int accnum;
String name;
int balance;


	public BankAccount(int accnum, String name, int balance) {
	super();
	this.accnum = accnum;
	this.name = name;
	this.balance = balance;
}
void deposit() 
{
	System.out.println("Enter amount to Deposit");
	try (Scanner sc = new Scanner(System.in)) {
		int a=sc.nextInt();
		balance+=a;
	}
	System.out.println("deposit sucessful"+ " "+balance);
}

void withdraw() 
{
	System.out.println("Enter withdraw amount");
	try (Scanner sc = new Scanner(System.in)) {
		int b=sc.nextInt();
		if(b>balance)
			System.out.println("withdrawal amount exceed balance");
		else
			System.out.println("withdraw sucessful"+" " +b);
		    balance-=b;
	}
	System.out.println(balance);
	
	
}
 void showbalance() {
	 System.out.println(balance);
	 
 }
	public static void main(String[] args) 
	
	{
		Scanner sc=new Scanner(System.in);
		BankAccount b=new BankAccount(9392,"Prashanth",80000);
		int choice;
	do {
		System.out.println("enter 1 to check balance");
		System.out.println("enter 2 to withdraw balance");
		System.out.println("enter 3 to deposit");
		System.out.println("enter 4 to exit");
		choice=sc.nextInt();
		switch(choice)
		{
		case 1:
			b.showbalance();
			break;
		case 2:
			b.withdraw();
			break;
		case 3:
			b.deposit();
			break;
		case 4:
			System.out.println("thank you");
			break;
		default:
			System.out.println("enter crt option");
		 
		}
	}while(choice!=4);
		
	

	}

}
