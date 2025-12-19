import java.util.*;
public class sumtillN
{
	public static void main()
	{
Scanner sc=new Scanner(System.in);
System.out.println("Enter n");
int n=sc.nextInt();
int sum=0;
double avg;
for(int i =0;i<=n;i++)
{
	sum+=i;
}
avg=sum/n;
System.out.println(sum);
System.out.println(avg);
	}
}