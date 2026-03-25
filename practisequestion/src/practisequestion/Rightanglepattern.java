package practisequestion;

import java.util.Scanner;

public class Rightanglepattern {
    
    void pattern1(int n) {
        for(int i=1;i<=n;i++) {
            for(int j=1;j<=i;j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    void pattern2(int n) {
        for(int i=1;i<=n;i++) {
            for(int j=n;j>=i;j--) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    void pattern3(int n)
    {
    	for(int i=1;i<=n;i++)
    	{
    		
    		for(int k=1;k<=n-i;k++)
    		{
    			System.out.print(" ");
    		}
    		for(int j=1;j<=i;j++)
    		{
    			System.out.print("*");
    		}
    		System.out.println();
    	}
    }
    
    void pattern4(int n)
    {
    	for(int i=1;i<=n;i++)
    	{
    		for(int j=1;j<=i;j++)
    		{
    			System.out.print("*");
    		}
    		System.out.println();
    	}
    	for(int i=1;i<=n;i++)
    	{
    		for(int j=n;j>=i;j--)
    		{
    			System.out.print("*");
    		}
    		System.out.println();
    	}
    }
    
    void pattern5(int n)
    {
    	for(int i=1;i<=n;i++)
    	{
    		
    		for(int k=1;k<=n-i;k++)
    		{
    			System.out.print(" ");
    		}
    		for(int j=1;j<=i;j++)
    		{
    			System.out.print("* ");
    		}
    		System.out.println();
    	}
    }
    
    void pattern6(int n)
    {
    	for(int i=1;i<=n;i++)
    	{
    		for(int k=1;k<=i-1;k++)
    		{
    			System.out.print(" ");
    		}
    		for(int j=1;j<=n-i+1;j++)
    		{
    			System.out.print("*");
    		}
    		System.out.println();
    	}
    }
    
    void pattern7(int n) {
        // Top half including middle
        for(int i=1; i<=n; i++) {
            for(int k=1; k<=n-i; k++) System.out.print(" ");
            for(int j=1; j<=i; j++) System.out.print("* ");
            System.out.println();
        }
        // Bottom half
        for(int i=1; i<n; i++) {
            for(int k=1; k<=i; k++) System.out.print(" ");
            // FIX: Changed j-- to j++ and used n-i
            for(int j=1; j<=n-i; j++) { 
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Rightanglepattern obj = new Rightanglepattern();
        obj.pattern1(n);
        System.out.println("");
        obj.pattern2(n);
        System.out.println("");
        obj.pattern3(n);
        System.out.println("");
        obj.pattern4(n);
        System.out.println("");
        obj.pattern5(n);
        System.out.println("");
        obj.pattern6(n);
        System.out.println("");
        obj.pattern7(n);
    }
}