import java.util.*;
public class largestof3
{
	public static void main()
	{
Scanner sc=new Scanner(System.in);
System.out.println("Enter a b c.");
int a=sc.nextInt();
int b=sc.nextInt();
int c=sc.nextInt();
int l=a;
if(a<=b||a<=c)
{
	if(b>a) l=b;
	if(c>a) l=c;
}
System.out.println(l);
	}
}