import java.util.*;
class Min
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0,num=0,min=0,i=0;

        int[] a=new int[n];
        for(i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        for(i=0;i<n;i++)
        {
            while(n>0)
            {
                if(a[i]>9)
                {
                    num=(a[i]%10) + (a[i]/10);
                    a[i]=num;
                }
                else
                {
                    a[i]=a[i];quick sort with an example array
                }
            break;
            }
        System.out.println(a[i]);
        }
        min=a[0];
        for(i=1;i<n;i++)
        {
            if(a[i]<min)
            {
                min=a[i];
            }
        }
        System.out.println(min);
    }
}
        