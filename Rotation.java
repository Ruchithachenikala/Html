import java.util.*;
class Push
{
    static void rotate(int[] a)
    {
        int temp=a[0],i;
        for(i=1;i<a.length;i++)
        {
            a[i-1]=a[i];
        }
        a[a.length-1]=temp;
    }
}
class Rotation
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter k value");
        int k=sc.nextInt();
        int a[]=new int[5];
        System.out.println("enter elements:");
        for(int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }
        if(k<0)
        {
            k=k+a.length;
        }
        for(int i=1;i<=k;i++)
        {
            Push.rotate(a);
        }
        for( int i=0;i<a.length;i++)
        {
        System.out.print(a[i]+" ");
        }
        
        sc.close();
    }
}