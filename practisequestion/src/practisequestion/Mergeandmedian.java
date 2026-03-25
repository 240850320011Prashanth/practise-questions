package practisequestion;

import java.util.Arrays;
import java.util.Scanner;

public class Mergeandmedian {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		double median;
		System.out.println("enter size of an array");
		int n=sc.nextInt();
		int []arr1=new int[n];
		for(int i=0;i<n;i++)
		{
			System.out.println("enter element into array");
			arr1[i]=sc.nextInt();
		
		}
		System.out.println("enter size of an 2 array");
		int b=sc.nextInt();
		int []arr2=new int[b];
		for(int i=0;i<b;i++)
		{
			System.out.println("enter element into array");
			arr2[i]=sc.nextInt();
		
		}
		int []m=new int[arr1.length+arr2.length];
		for(int i=0;i<arr1.length;i++)
		{
			m[i]=arr1[i];
		}
		for(int j=0;j<arr2.length;j++)
		{
			m[arr1.length+j]=arr2[j];
		}
					System.out.println(Arrays.toString(m));
		
	

	}

}
