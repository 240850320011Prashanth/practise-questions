package searchingandsorting;

public class Binarysearch {

	public static void main(String[] args) {
		int []arr= {3,5,6,8,12,15,16,19,21};
		int low=0;
	    int key=20;
		int high=arr.length-1;
		int mid=0;
		boolean found=false;
		while(low<=high)
		{
			mid=(low+high)/2;
			if(arr[mid]==key)
			{
				System.out.println("element found position "+mid+" with element "+arr[mid]);
				found =true;
				break;
			}
			if(key<arr[mid])
			{
				high=mid-1;
			}
			else
			{
				low=mid+1;
			}
		}
		if(found==false)
		{
			System.out.println("element not found");
		}
	
	}

}
