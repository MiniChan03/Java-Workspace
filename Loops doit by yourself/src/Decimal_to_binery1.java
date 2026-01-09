 import java.util.Scanner;

public class Decimal_to_binery1 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number:");
		int n=sc.nextInt();
		int r,base=1,temp=n;
		String bin=" ";
		while(n>0)
		{
			r=n%2;
			bin=r+bin;
			n=n/2;
		}
		System.out.println("binery to decimal of"+temp+"is:"+bin);

	}

}
