package vishnuvnair;

import java.util.Scanner;

public class primebtw {

	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.println("enter the fist number");
		int fs=Sc.nextInt();
		System.out.println("enter the second number");
		int ls=Sc.nextInt();
		int prime=0;
		for(int i=fs;i<ls;i++)
		{
			for(int j=2;j<=i-1;j++)
			{
				if(i%j==0)
				{
					prime=1;
					break;
				}
			}
			if(prime==0)
			{
				System.out.println(i+" ");
			}
		}
		
	}

}
