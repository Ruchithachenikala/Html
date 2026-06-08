import java.util.Scanner;
class Example3
{
    public static void main(String args[])
    {
        int n,sum=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        n=sc.nextInt();
        int rno[]=new int[n];
        for(int i=0;i<n;i++)
        {
            rno[i]=i+1;
            sum=sum+rno[i];
        }
        System.out.println("sum of elements in an array:"+sum);
        sc.close();
    }
}