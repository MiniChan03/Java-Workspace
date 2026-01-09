
public class Idemo2 {

	public Xyz xyz()
	{
		Xyz x1=new Xyz()
				{
			Xyz x1=new Xyz() {
				public void funX()
				{
					System.out.println("** funX of Anonymous innre class**");
				}
				public void funY()
				{
					System.out.println("**funY of Anonymous innre class**");
				}
				public String tostring()
				{
					String s1="Thi is object of Anonymous innre class";
				}
			};	
		return(x1);
				}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
