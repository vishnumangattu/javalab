package vishnuvnair;

import java.util.Scanner;

public class matrixsearch {

	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.println("enter the no of rows :");
		int row=Sc.nextInt();
		System.out.println("enter the no of columns :");
		int col=Sc.nextInt();
		int [][] arr=new int [row][col];
		System.out.println("enter the elements :");
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				arr[i][j]=Sc.nextInt();
			}
		}
		System.out.println("enter the element to search :");
		int key=Sc.nextInt();
		int flag=0;
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				if(arr[i][j]==key)
				{
					System.out.println("the element "+key+" found at position "+(i+1)+" th row and "+(j+1)+"th column");
					flag=1;
					break;
				}
			}
			
			System.out.println();
		}
		if(flag==0)
		{
			System.out.println("the element not found");
		}
	}

}
