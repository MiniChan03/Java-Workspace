import java.util.Scanner;

public class Cubesof_digits_ofano {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		int n=sc.nextInt();
		int r=0,cube=1,temp=n;
		while(n!=0)
		{
			r=n%10;
			cube=r*r*r;
			n=n/10;
		
		System.out.println("given number of a cubes of a number"+cube);
		}
	}

}
