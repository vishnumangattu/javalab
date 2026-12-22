package vishnuvnair;

import java.util.Scanner;

public class sumofmatrix {

	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.println("enter the no of rows :");
		int row=Sc.nextInt();
		System.out.println("enter the no of columns :");
		int col=Sc.nextInt();
		int [][] arr1=new int [row][col];
		int [][] arr2=new int [row][col];
		int [][] arr3=new int [row][col];
		System.out.println("enter the elements of first matrix :");
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				arr1[i][j]=Sc.nextInt();
			}
		}
		System.out.println("enter the elements of second matrix :");
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				arr2[i][j]=Sc.nextInt();
			}
		}
		for(int i=0;i<arr1.length;i++)
		{
			for(int j=0;j<arr1[i].length;j++)
			{
				arr3[i][j]=(arr2[i][j]+arr1[i][j]);
			}
			
		}
		System.out.println("the first matrix");
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				System.out.print(arr1[i][j]+ " ");
			}
			System.out.println();
		}
		System.out.println("the second matrix");
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				System.out.print(arr2[i][j]+ " ");
			}
			System.out.println();
		}
		System.out.println("the sum of matrix");
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				System.out.print(arr3[i][j]+ " ");
			}
			System.out.println();
		}

	}

}
