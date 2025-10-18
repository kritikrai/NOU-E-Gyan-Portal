import java.util.*;
class array
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
int arr[]=new int[10];
int i,sum=0;
double avg;
System.out.println("Enter ten  numbers :");
for(i=0;i<10;i++)
{
arr[i]=sc.nextInt();
sum=sum+arr[i];
}
avg=(float)sum/10;
System.out.println("sum ="+sum);
System.out.println("Avarage="+avg);
}
}
