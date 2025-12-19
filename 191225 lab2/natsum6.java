import java.util.*;
public class natsum6
{
	static int NumberSum(int n)
{
	int sum=n*(n+1)/2;
	return sum;
}
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
	System.out.println("Enter n: ");
        int n=sc.nextInt();
	System.out.println("sum till n: "+NumberSum(n));
    }	
}