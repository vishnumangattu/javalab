package vishnuvnair;
import java.util.Scanner;

public class userinput {
	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.println("enter the number");
		int num=Sc.nextInt();
		System.out.println("enter a decimal number");
		double dec=Sc.nextDouble();
		System.out.println("enter a word");
		String word=Sc.next();
		Sc.nextLine();
		System.out.println("enter a line");
		String line=Sc.nextLine();
		System.out.println("enter a charcter");
		char ch=Sc.next().charAt(0);
		System.out.println("Number :"+num);
		System.out.println("Decimal :"+dec);
		System.out.println("Word :"+word);
		System.out.println("Line :"+line);
		System.out.println("Char :"+ch);
		
		}
}
