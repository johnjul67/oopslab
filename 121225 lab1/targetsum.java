import java.util.*;
public class TargetSum
{
public static void main()
{
Scanner sc=new Scanner(System.in);
System.out.println("n: ");
int n=sc.nextInt();
int arr[]=new int[n];
System.out.println("Enter array elements: ");
for(int i=0;i<n;i++) arr[i]=sc.nextInt();

System.out.println("key: ");
int key=sc.nextInt();

for(int i=0;i<n;i++) 
{
	if(arr[i]==key)
		System.out.println(key+"found at"+(i+1));
}
for(int i=0;i<n;i++) System.out.println(arr[i]);
}
}