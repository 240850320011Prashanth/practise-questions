package searchingandsorting;

import java.util.ArrayList;

public class Linear1 {
	public static void main(String[] args) {
		int[] arr= {10,5,20,5,30,5};
		int target=5;
		ArrayList<Integer>arr1=new ArrayList<>();
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==target)
				arr1.add(i);
			
		}
		System.out.println(arr1);
		
	}

}
