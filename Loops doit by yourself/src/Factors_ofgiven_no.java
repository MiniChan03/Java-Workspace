import java.util.Scanner;

public class Factors_ofgiven_no {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		for(int i=1;i<=n/2;i++)
		{
			if(n%i==0)
			{
				System.out.print(i+" ");
				
			}
			
		}

	}

}
