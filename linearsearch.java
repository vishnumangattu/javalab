package vishnuvnair;
import java.util.Scanner;
public class linearsearch {
	public static int linear(int [] arr,int search)
	{	
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==search)
			{
				return i;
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
