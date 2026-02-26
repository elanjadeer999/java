package java_programs;
class helper{
	static int multiply(int a, int b)
	{
return a*b;
}
static double multiply(double a,double b)
{
	return a*b;
}
}

public class polymorphisam_mthode_overlading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println(helper.multiply(2,6));
System.out.println(helper.multiply(2.2, 1.2));
	}

}
