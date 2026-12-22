package vishnuvnair;

public class string {

	public static void main(String[] args) {
		String str1="hello world";
		String str2="hello world";
		String str3= new String("hello world");
		char [] data= {'h','e','l','l','o'};
		String str4=new String(data);
		int num=10;
		int num2=20;
		if(str1.equalsIgnoreCase(str2))
		{
			System.out.println("both are same");
		}
		else
		{
			System.out.println("both are different");
		}
		
		//string functions
		
		System.out.println("length of string"+str1.length());
		
		//substring (start index)
		//print all characters from start index
		System.out.println("sub string : "+str1.substring(2));
		
		//substring from start to end
		
		System.out.println("substring : "+str1.subSequence(2,5));
		
		String str5="john";
		String str6="peter";
		System.out.println(str5.compareTo(str6));
		System.out.println(str6.indexOf('e'));
		System.out.println(str6.lastIndexOf('e'));
		System.out.println(str6.indexOf('z'));
		System.out.println(str6.charAt(0));
		//replace the letter from a string
		System.out.println(str6.replace('j', 'r'));
		

	}

}


