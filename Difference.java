import java.util.*;
class Difference
{
    public static void main(String args[])
    {
        int a[]=new int[5];
        Scanner sc=new Scanner(System.in);
        int diff=0;
        System.out.println("enter elements");
        for (int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }
        int max=a[0];
        int min=a[0];
        for(int i=0;i<a.length;i++)
        {
            if(a[i]>max)
            {
                max=a[i];
            }
            if(a[i]<min)
            {
                min=a[i];
            }
        }     
        diff=max-min;  
        System.out.println("difference "+diff);
    }
}