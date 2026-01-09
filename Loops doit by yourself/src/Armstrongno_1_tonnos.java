import java.util.Scanner;

public class Armstrongno_1_tonnos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number:");
		int n=sc.nextInt();
		int r,c;
		for(int i=100;i<=n;i++)
		{
			int sum=0;
			int temp=i;
			while(temp>0)
			{
				r=temp%10;
				c=r*r*r;
				temp=temp/10;
				sum=sum+c;
			}
			if(sum==i)
			{
				System.out.println(i+" ");
			}
			
		}

	}

}
