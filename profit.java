import java.util.*;
class MaxProfit
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int profit=0;
        int num[]=new int[n];
        for(int i=0;i<n;i++)
        {
            num[i]=sc.nextInt();
        }
        for(int i=0;i<n-1;i++)
        {
            if(num[i+1]>num[i])
            {
                profit=profit+(num[i+1]-num[i]);
            }
        }
        System.out.println(profit);
        sc.close();
    }
}