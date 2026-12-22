package vishnuvnair;

public class twodarray {

	public static void main(String[] args) {
		int [][] matrix1=new int[2][3];
		matrix1[0][0]=10;
		matrix1[0][1]=20;
		matrix1[0][2]=30;
		matrix1[1][0]=40;
		matrix1[1][1]=50;
		matrix1[1][2]=60;
		
		int[][] matrix2= {{11,21,31},{41,51,61}};
		System.out.println("matrix 1");
		for(int i=0;i<matrix1.length;i++)
		{
			for(int j=0;j<matrix1[i].length;j++)
			{
				System.out.print(matrix1[i][j]+ " ");
			}
			System.out.println();
		}
		
		System.out.println("matrix 2");
		for(int [] row : matrix2)
		{
			for(int col: row)
			{
				System.out.print(col + " ");
			}
			System.out.println();
		}
	}

}
