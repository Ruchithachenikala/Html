import java.util.*;
class SpecialNum
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0,temp,flag=n;
        while(n>0)
        {
            temp=n%10;
            int fact=1;
            for(int i=1;i<=temp;i++)
            {
                fact=fact*i;
            }
            sum=sum+fact;
            n=n/10;
        }
        if(flag==sum)
        {
            System.out.println("Special Number");
        }
        else
        {
            System.out.println("Not a Special Number");
        }
        sc.close();
    }
}