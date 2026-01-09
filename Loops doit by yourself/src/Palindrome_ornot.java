import java.util.Scanner;

public class Palindrome_ornot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		int r=0,rev=0,temp=n;
		while(n!=0)
		{
			r=n%10;
			rev=rev*10+r;
			n=n/10;
		}
		if(temp==rev)
		{
			System.out.println("Given number is Palindrome");
		}
		else
		{
			System.out.println("given number is not a Palindrome");
		}
	}

}
