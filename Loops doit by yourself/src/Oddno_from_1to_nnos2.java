import java.util.Scanner;

public class Oddno_from_1to_nnos2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number:");
		int n=sc.nextInt();
		for(int i=1;i<=n;i+=2)
		{
			if(i%2==0)
			{
				System.out.print(" ");
			}
			else
				System.out.print(i+" ");
		}

	}

}



