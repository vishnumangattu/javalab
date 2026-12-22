package vishnuvnair;

import java.util.Scanner;
public class account {

	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		System.out.println("enter the account balance :");
		int accbal=Sc.nextInt();
		if(accbal>0)
		{
			System.out.println("the current balance is "+accbal);
			System.out.println("enter the withdrawl amount");
			int wamt=Sc.nextInt();
			if(wamt>0 && wamt%100==0)
			{
				if(wamt<=accbal)
				{
					accbal=accbal-wamt;
					System.out.println("withdrawl sucess of amount ruppees "+wamt);
					System.out.println("the current balance is "+accbal);
				}
				else
				{
					System.out.println("failed due to insufficient balance");
				}
			}
			else
			{
				System.out.println("invalid withdrawl amount");
			}
		}
		else
		{
			System.out.println("invalid balance amount");
		}
		

	}

}
