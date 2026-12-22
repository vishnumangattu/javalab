package vishnuvnair;

import java.util.Scanner;

public class bubblesort {
	public static void bubble(int [] arr)
	{
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr.length-i-1;j++)
			{
			if(arr[j]>arr[j+1])
			{
				int temp=arr[j];
				arr[j]=arr[j+1];
				arr[j+1]=temp;
			}
			}
		}
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the size");
		int  size=sc.nextInt();
		int[] nums=new int[size];
		System.out.println("enter the elements");
		for(int i=0;i<size;i++)
		{
			nums[i]=sc.nextInt();
		}
		System.out.println("array elements before sort");
		for(int value:nums)
		{
			System.out.print(value+"\t");
		}
		bubble(nums);
		System.out.println("\nsorted array is :");
		for(int value:nums)
		{
			System.out.print(value+"\t");
		}
	}

}
