import java.util.Scanner;
class Example1
{
    public static void main(String args[])
    {
        int n;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        n=sc.nextInt();
        int rno[]=new int[n];
        for(int i=0;i<n;i++)
        {
            rno[i]=i+1;
            System.out.println("Element"+(i+1)+":"+rno[i]);
        }
    }
}