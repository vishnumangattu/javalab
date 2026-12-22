package vishnuvnair;

import java.util.Scanner;

public class binary {
	public static int linear(int [] arr,int search)
	{	
		int low=0;
		int high=(arr.length-1);
		
		
		while(low<=high)
		{
			int mid=(low+high)/2;
			if(arr[mid]==search)
			{
				return mid;
			}
			else if(search<arr[mid])
			{
				high=mid-1;
			}
			else
			{
				low=mid+1;
			}
		}
		return -1;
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
		System.out.println("array elements");
		for(int value:nums)
		{
			System.out.print(value+"\t");
		}
		System.out.println("\nenter the element to search");
		int search=sc.nextInt();
		int ret=linear(nums,search);
		if(ret==-1)
		{
		System.out.println(search +" not found");
		}
		else
		{
			System.out.println(search + "found at "+(ret+1));
		}
	
	}
	
	
}
