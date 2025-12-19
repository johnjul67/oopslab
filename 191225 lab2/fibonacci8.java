import java.util.*;
public class fibonacci8
{
	static	void fib(int n)
{
	int n1 = 0, n2 = 1;

        for (int i = 0; i < n; i++) 
	{
            System.out.print(n1 + " ");
		int n3 = n2 + n1;
            n1 = n2;
            n2 = n3;
        }
}
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
	System.out.println("Enter n: ");
        int n=sc.nextInt();
	System.out.println("Fibonacci series till "+n+": ");
	fib(n);
    }	
}