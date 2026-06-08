import java.util.*;
class Palindromic
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n/2;i++)
        {
            for(int j=n-1;j>=n/2;j--)
            {
                if(arr[i]==arr[j])
                {
                    count++;
                }
            }
        }
        if(count==(n/2))
        {
            System.out.println("palindromic array");
        }
        else
        {
            System.out.println("not a palindromic array");
        }
        sc.close();
    }
}