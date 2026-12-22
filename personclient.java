package vishnuvnair;
import java.util.Scanner;
public class personclient {

	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		person p1=new person();
		person p2=new person();
		System.out.println(p1);
		System.out.println(p2);
		p1.setName("john");
		p1.setAge(25);
		p1.setAdress("afgh");
		System.out.println(p1);
		p2.setAll("abc", 25, "asdfghjkl");
		System.out.println(p2);
	}

}
