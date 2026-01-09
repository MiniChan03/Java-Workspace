import java.util.Scanner;

public class Find_fstandlst_digit_of_ano {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		int rem=0,temp=n;
		rem=n%10;
		while(n>10)
		{
			n=n/10;	
		}
		System.out.println("the First & last number in the  "+n+","+rem);

	}

}
