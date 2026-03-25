package searchingandsorting;

public class Linear2 {

	public static void main(String[] args) {
		String s="Hyderbad";
		char target='e';
		char [] a=s.toCharArray();
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==target)
				System.out.println("chacter found at index "+ i );
		}
	}
        
}
