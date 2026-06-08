import java.util.Scanner;
class ArrayCount
{
    public static void main(String args[])
    {
        int a[]=new int[5];
        int evencount=0, oddcount=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array elements:");
        for(int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }
        for(int i=0;i<a.length;i++)
        {
            if(a[i]%2==0)
            {
                evencount++;
            }
            else
            {
                oddcount++;
            }
        }
        System.out.println("Even count: "+evencount);
        System.out.println("Odd count: "+oddcount);
    }
}