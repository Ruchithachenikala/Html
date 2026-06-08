import java.util.*;
class LargestElement
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int large;
        int min;
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        large=a[0];
        min=a[0];
        for(int i=1;i<n;i++)
        {
            if(a[i]>large)
            {
                large=a[i];
            }
            if(a[i]<min)
            {
                min=a[i];
            }
        }
        System.out.println("Largest element in the array is: "+large);
        System.out.println("Smallest element in the array is: "+min);
    }
}