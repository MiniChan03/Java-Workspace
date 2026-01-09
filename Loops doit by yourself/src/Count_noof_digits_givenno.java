import java.util.Scanner;

public class Count_noof_digits_givenno {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		int r,count=0,temp=n;
		while(n!=0)
		{
			r=n%10;
			count++;
			n=n/10;
		}
		System.out.println(temp+"count no of digits in the given no is:"+count);

	}

}
