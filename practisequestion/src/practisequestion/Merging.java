package practisequestion;

import java.util.Arrays;
import java.util.Scanner;

public class Merging {

	public static void main(String[] args) 
	{
		int arr1[]= {1,2,3};
		int arr2[]= {4,5,6};
		int k=0;
		for(int i=0;i<arr1.length;i++)
		{
			arr1[k++]=arr1[i];
		}
		for(int i=0;i<arr2.length;i++)
		{
			arr1[k++]=arr2[i];
		}
		System.out.println(Arrays.toString(arr1));
	}

}
