package searchingandsorting;

public class Linear {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] numbers= {12,45,7,23,56,89,3};
		int target=23;
		for(int i=0;i<numbers.length;i++)
		{
			if(numbers[i]==target)
			{
				System.out.println(i);
			}
		}

	}

}
