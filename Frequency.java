import java.util.*;
class Frequency
{
    public static void main(String args[])
    {
        int a[]=new int[6];
        Scanner sc=new Scanner(System.in);
        System.out.println("enter target");
        int target=sc.nextInt();
        int count=0;
        System.out.println("enter elements");
        for (int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }
        for(int i=0;i<a.length;i++)
        {
            if(a[i] == target)
            {
                count++;
            }
        }
        System.out.println("frequency"+count);
    }
}