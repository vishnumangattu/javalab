package vishnuvnair;

import java.util.Scanner;

public class transpose {

	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.println("enter the no of rows :");
		int row=Sc.nextInt();
		System.out.println("enter the no of columns :");
		int col=Sc.nextInt();
		int [][] arr=new int [row][col];
		int [][] trans=new int [col][row];
		System.out.println("enter the elements :");
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				arr[i][j]=Sc.nextInt();
			}
		}
		System.out.println("the given matrix");
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				System.out.print(arr[i][j]+ " ");
			}
			System.out.println();
		}
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				trans[j][i]=arr[i][j];
			}
		}
		System.out.println("the transpose matrix");
		for(int i=0;i<col;i++)
		{
			for(int j=0;j<row;j++)
			{
				System.out.print(trans[i][j]+ " ");
			}
			System.out.println();
		}
	}

}
