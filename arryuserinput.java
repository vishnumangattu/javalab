package vishnuvnair;
import java.util.Scanner;
public class arryuserinput {
	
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
	}

}
