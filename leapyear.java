package vishnuvnair;

import java.util.Scanner;

public class leapyear {
	public static void main(String[] args)
	{
		Scanner Sc=new Scanner(System.in);
		System.out.println("enter the year :");
		int year=Sc.nextInt();
		if(year%100==0)
		{
			if(year%400==0)
			{
			System.out.println(year+" is a leap year");
			}
			else
			{
				System.out.println(year+" is not a leap year");
			}
		}
		else
		{
			if(year%4==0)
			{
				System.out.println(year+" is a leap year");
			}
			else
			{
				System.out.println(year+" is not a leap year");
			}
		}
	}
}