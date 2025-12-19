import java.util.*;
public class factorial7
{
	static 	double fact(int n)
{
	double f=1.0;
	for(int i=1;i<=n;i++)
		f*=i;
	return f;
}
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
	System.out.println("Enter n: ");
        int n=sc.nextInt();
	System.out.println("factorial of "+n+": "+fact(n));
    }	
}