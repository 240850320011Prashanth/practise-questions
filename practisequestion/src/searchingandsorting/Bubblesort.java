package searchingandsorting;

import java.util.Arrays;

public class Bubblesort {

	public static void main(String[] args) {
		int arr[]= {2,1,4,3,5,6};
		int count=0;
		for(int i=0;i<arr.length-1;i++)
		{
			for(int j=0; j<arr.length-i-1;j++)
			{
				
				if(arr[j]>arr[j+1])
				{
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
					count=count+1;
				}
			}
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(count);
 
	}

}
