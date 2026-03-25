package practisequestion;

import java.util.Scanner;

public class Twosum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		int target=9;
		System.out.println("enter size of an array");
		int n=sc.nextInt();
		int []arr=new int[n];
		for(int i=0;i<n;i++)
		{
			System.out.println("enter element into array");
			arr[i]=sc.nextInt();
		
		}
	
		for(int i=0;i<n;i++)
		{
			System.out.print(arr[i]+" ");
			
		}
		System.out.println(" ");
        for(int i=0;i<arr.length;i++)
        {
        	for (int j=i+1;j<arr.length;j++)
        	{
        		if (arr[i]+arr[j]==target)
        		{
        			System.out.println(i+" "+j);
        			break;
        		}
        	}
        }
		
	}

}
