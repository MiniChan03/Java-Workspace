import java.util.Scanner;

public class Binery_to_decimal1 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the Binery number:");
		int n=sc.nextInt();
		int dec=0,r,base=1,temp=n;
		while(n>0)
		{
			r=n%10;
			dec=dec+r*base;
			base=base*2;
			n=n/10;
		}
		System.out.println("binery to decimal of"+temp+"is:"+dec);

	}
}
