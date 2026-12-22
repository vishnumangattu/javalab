package vishnuvnair;

public class arrr {

	public static void main(String[] args) {
		int [] numbers1= {23,45,23,89,75};
		int [] numbers2=new int[5];
		numbers2[0]=48;
		numbers2[1]=54;
		numbers2[2]=78;
		numbers2[3]=56;
		numbers2[4]=99;
		System.out.println("array elements");
		for(int i=0;i<numbers1.length;i++)
		{
			System.out.println(numbers1[i]+"\t");
		}
		System.out.println("array elements");
		for(int value:numbers2)
		{
			System.out.println(value+"\t");
		}
	}

}
