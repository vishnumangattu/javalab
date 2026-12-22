package vishnuvnair;
import java.util.Scanner;
public class input2darray {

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
		
		System.out.println("the given matrix");
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				System.out.print(arr[i][j]+ " ");
			}
			System.out.println();
		}
	}

}
